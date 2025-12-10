package com.Mobile.GYM_connect.Controller;

import com.Mobile.GYM_connect.Models.Client;
import com.Mobile.GYM_connect.Repository.ClientRepository;
import com.Mobile.GYM_connect.Service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class ForgotPasswordController {

    @Autowired
    private ClientRepository clientRepository;

    @Autowired
    private EmailService emailService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // Récupération du mot de passe
    @PostMapping("/forgot-password")
    public ResponseEntity<?> forgotPassword(@RequestBody ForgotPasswordRequest request) {
        try {
            // Recherche de l'utilisateur par email
            Optional<Client> clientOpt = clientRepository.findByEmail(request.getEmail());
            
            if (clientOpt.isEmpty()) {
                return new ResponseEntity<>("Email introuvable", HttpStatus.NOT_FOUND);
            }
            
            Client client = clientOpt.get();
            
            // Générer un mot de passe temporaire (améliorable)
            String tempPassword = generateTempPassword();
            
            // Chiffrer le nouveau mot de passe
            String hashedPassword = passwordEncoder.encode(tempPassword);
            client.setMotDePasse(hashedPassword);
            clientRepository.save(client);
            
            // Envoyer l'email de réinitialisation
            emailService.sendPasswordResetEmail(client.getEmail(), tempPassword);
            
            return ResponseEntity.ok("Le mot de passe temporaire a été envoyé par email");
            
        } catch (Exception e) {
            return new ResponseEntity<>("Erreur lors de la réinitialisation : " + e.getMessage(), 
                    HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    // Générer un mot de passe temporaire
    private String generateTempPassword() {
        // Mot de passe temporaire simple (peut être amélioré)
        return "TempPass" + (int)(Math.random() * 10000);
    }
    
    // DTO de requête
    public static class ForgotPasswordRequest {
        private String email;
        
        public String getEmail() {
            return email;
        }
        
        public void setEmail(String email) {
            this.email = email;
        }
    }
}

