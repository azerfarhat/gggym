package com.Mobile.GYM_connect.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

// Service d'envoi d'e-mails
@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    // Envoyer un e-mail de réinitialisation de mot de passe
    public void sendPasswordResetEmail(String toEmail, String password) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(toEmail);
            message.setFrom("azerfarhat@gmail.com");
            message.setSubject("Réinitialisation du mot de passe - GymConnect");
            message.setText("Bonjour et bienvenue sur GymConnect !\n\n" +
                    "Votre mot de passe temporaire est : " + password + "\n\n" +
                    "Merci de changer votre mot de passe après connexion.\n\n" +
                    "Cordialement,\n" +
                    "L'équipe GymConnect");
            
            mailSender.send(message);
            System.out.println("Email envoyé avec succès à : " + toEmail);
        } catch (Exception e) {
            System.err.println("Échec d'envoi de l'e-mail: " + e.getMessage());
            throw new RuntimeException("Échec d'envoi de l'e-mail: " + e.getMessage());
        }
    }
}

