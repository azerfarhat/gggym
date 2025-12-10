package com.Mobile.GYM_connect.Controller;

import com.Mobile.GYM_connect.Models.HeureTravail;
import com.Mobile.GYM_connect.Repository.HeureTravailRepository;
import com.Mobile.GYM_connect.Repository.CoachRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalTime;
import java.util.List;

@RestController
@RequestMapping("/api/heures-travail")
public class HeureTravailController {

    @Autowired
    private HeureTravailRepository heureTravailRepository;

    @Autowired
    private CoachRepository coachRepository;

    // Enregistrer les heures de travail d'un coach (Admin uniquement)
    @PostMapping("/coach/{coachId}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<?> saveHeuresTravail(@PathVariable Long coachId, 
                                                @RequestBody List<HeureTravailRequest> requests) {
        // Supprimer les heures existantes du coach
        List<HeureTravail> existing = heureTravailRepository.findByCoachId(coachId);
        heureTravailRepository.deleteAll(existing);
        
        // Enregistrer les nouvelles heures
        for (HeureTravailRequest req : requests) {
            HeureTravail heureTravail = new HeureTravail();
            heureTravail.setCoach(coachRepository.findById(coachId)
                    .orElseThrow(() -> new RuntimeException("Coach introuvable")));
            heureTravail.setJourSemaine(req.getJourSemaine());
            heureTravail.setHeureDebut(LocalTime.parse(req.getHeureDebut()));
            heureTravail.setHeureFin(LocalTime.parse(req.getHeureFin()));
            heureTravailRepository.save(heureTravail);
        }
        
        return ResponseEntity.ok("Heures de travail enregistrées avec succès");
    }

    // Récupérer les heures de travail d'un coach
    @GetMapping("/coach/{coachId}")
    public ResponseEntity<List<HeureTravail>> getHeuresTravailByCoach(@PathVariable Long coachId) {
        List<HeureTravail> heures = heureTravailRepository.findByCoachId(coachId);
        return ResponseEntity.ok(heures);
    }

    // DTO de requête
    public static class HeureTravailRequest {
        private String jourSemaine;
        private String heureDebut;
        private String heureFin;

        public String getJourSemaine() {
            return jourSemaine;
        }

        public void setJourSemaine(String jourSemaine) {
            this.jourSemaine = jourSemaine;
        }

        public String getHeureDebut() {
            return heureDebut;
        }

        public void setHeureDebut(String heureDebut) {
            this.heureDebut = heureDebut;
        }

        public String getHeureFin() {
            return heureFin;
        }

        public void setHeureFin(String heureFin) {
            this.heureFin = heureFin;
        }
    }
}

