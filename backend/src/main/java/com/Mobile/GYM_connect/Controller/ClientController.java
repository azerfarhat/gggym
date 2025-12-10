package com.Mobile.GYM_connect.Controller;

import com.Mobile.GYM_connect.Models.Client;
import com.Mobile.GYM_connect.Models.Abonnement;
import com.Mobile.GYM_connect.Controller.Enums.StatutAbonnement;
import com.Mobile.GYM_connect.Repository.AbonnementRepository;
import java.security.Principal;
import java.time.LocalDate;
import java.util.Optional;
import com.Mobile.GYM_connect.Request.dto.LoginRequestDto;
import com.Mobile.GYM_connect.Request.dto.RegisterRequestDto;
import com.Mobile.GYM_connect.Response.dto.ClientProfileResponseDto;
import com.Mobile.GYM_connect.Response.dto.LoginResponseDto;
import com.Mobile.GYM_connect.Response.dto.RegisterResponseDto;
import com.Mobile.GYM_connect.Service.ClientService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth") // Préfixe pour toutes les routes de ce contrôleur
public class ClientController {

    private final ClientService clientService;

    private final AbonnementRepository abonnementRepository;

    @Autowired
    public ClientController(ClientService clientService, AbonnementRepository abonnementRepository) {
        this.clientService = clientService;
        this.abonnementRepository = abonnementRepository;
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerClient(@Valid @RequestBody RegisterRequestDto requestDto) {
        try {
            Client newClient = new Client();
            newClient.setNom(requestDto.getNom());
            newClient.setPrenom(requestDto.getPrenom());
            newClient.setEmail(requestDto.getEmail());
            newClient.setMotDePasse(requestDto.getMotDePasse());
            newClient.setTelephone(requestDto.getTelephone());
            newClient.setSexe(requestDto.getSexe());
            newClient.setAge(requestDto.getAge());
            newClient.setPoids(requestDto.getPoids());
            newClient.setTaille(requestDto.getTaille());

            Client savedClient = clientService.registerClient(newClient);

            RegisterResponseDto response = new RegisterResponseDto(
                    savedClient.getEmail(),
                    "Client créé avec succès."
            );

            return new ResponseEntity<>(response, HttpStatus.CREATED);

        } catch (IllegalStateException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.CONFLICT);
        } catch (Exception e) {
            return new ResponseEntity<>("Une erreur est survenue lors de l'inscription.", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginClient(@RequestBody LoginRequestDto requestDto) {
        try {
            LoginResponseDto response = clientService.loginClient(requestDto.getEmail(), requestDto.getMotDePasse());
            return ResponseEntity.ok(response); // 200 OK

        } catch (UsernameNotFoundException | BadCredentialsException e) {
            return new ResponseEntity<>("Email ou mot de passe invalide.", HttpStatus.UNAUTHORIZED); // 401 Unauthorized
        } catch (Exception e) {
            return new ResponseEntity<>("Une erreur est survenue lors de la connexion.", HttpStatus.INTERNAL_SERVER_ERROR); // 500
        }
    }
    @GetMapping("/profile")
    public ResponseEntity<?> getUserProfile(Principal principal) {
        try {
            // principal.getName() retourne l' emailcontenu dans le Token
            String email = principal.getName();

            // On cherche le client en base de données (Assure-toi d'avoir une méthode findByEmail dans ton Service)
            Client client = clientService.loadClientByEmail(email);

            if (client == null) {
                return new ResponseEntity<>("Client introuvable", HttpStatus.NOT_FOUND);
            }

                Optional<Abonnement> activeSubOpt = abonnementRepository
                    .findTopByClientEmailAndStatutAndDateFinGreaterThanEqualOrderByDateFinDesc(
                        email,
                        StatutAbonnement.ACTIF,
                        LocalDate.now()
                    );

                boolean abonnementActif = activeSubOpt.isPresent();
                String typeAbonnementNom = activeSubOpt.map(a -> a.getTypeAbonnement().getNomType()).orElse(null);
                String abonnementDateFin = activeSubOpt.map(a -> a.getDateFin().toString()).orElse(null);

                // On prépare la réponse
                ClientProfileResponseDto response = new ClientProfileResponseDto(
                    client.getNom(),
                    client.getPrenom(),
                    client.getEmail(),
                    client.getTelephone(),
                    client.getAge(),
                    client.getPoids(),
                    client.getTaille(),
                    abonnementActif,
                    typeAbonnementNom,
                    abonnementDateFin
                );

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            return new ResponseEntity<>("Erreur lors de la récupération du profil", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}