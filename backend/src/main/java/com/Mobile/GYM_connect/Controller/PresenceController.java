package com.Mobile.GYM_connect.Controller;

import com.Mobile.GYM_connect.Models.Presence;
import com.Mobile.GYM_connect.Repository.PresenceRepository;
import com.Mobile.GYM_connect.Repository.CoachRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/presences")
public class PresenceController {

    @Autowired
    private PresenceRepository presenceRepository;

    @Autowired
    private CoachRepository coachRepository;

    // création ou mise à jour de la présence (Secrétaire et Admin)
    @PostMapping
    @PreAuthorize("hasAuthority('SECRETAIRE') or hasAuthority('ADMIN')")
    public ResponseEntity<Presence> createOrUpdatePresence(@RequestBody PresenceRequest request) {

        // CORRECTION ICI : Conversion du String en LocalDate
        LocalDate presenceDate = request.getDateAsLocalDate();

        // Recherche d'une présence existante avec le LocalDate
        Presence presence = presenceRepository.findByCoachIdAndDate(
                        request.getCoachId(), presenceDate)
                .orElse(new Presence());

        // Mise à jour ou création
        presence.setCoach(coachRepository.findById(request.getCoachId())
                .orElseThrow(() -> new RuntimeException("Le coach n'existe pas")));

        // CORRECTION ICI : Utilisation de la variable convertie (LocalDate)
        presence.setDate(presenceDate);
        presence.setPresent(request.isPresent());

        Presence saved = presenceRepository.save(presence);
        return ResponseEntity.ok(saved);
    }

    // Récupérer les présences par date
    @GetMapping("/date/{date}")
    @PreAuthorize("hasAuthority('SECRETAIRE') or hasAuthority('ADMIN')")
    public ResponseEntity<List<Presence>> getPresencesByDate(@PathVariable String date) {
        LocalDate localDate = LocalDate.parse(date);
        List<Presence> presences = presenceRepository.findByDate(localDate);
        return ResponseEntity.ok(presences);
    }

    // Récupérer les présences par coach
    @GetMapping("/coach/{coachId}")
    public ResponseEntity<List<Presence>> getPresencesByCoach(@PathVariable Long coachId) {
        List<Presence> presences = presenceRepository.findByCoachId(coachId);
        return ResponseEntity.ok(presences);
    }

    // DTO pour la requête
    public static class PresenceRequest {
        private Long coachId;
        private String date;
        private boolean isPresent;

        public Long getCoachId() {
            return coachId;
        }

        public void setCoachId(Long coachId) {
            this.coachId = coachId;
        }

        public String getDate() {
            return date;
        }

        public void setDate(String date) {
            this.date = date;
        }

        // Méthode helper pour convertir le String en LocalDate
        public LocalDate getDateAsLocalDate() {
            return LocalDate.parse(date);
        }

        public boolean isPresent() {
            return isPresent;
        }

        public void setPresent(boolean present) {
            isPresent = present;
        }
    }
}