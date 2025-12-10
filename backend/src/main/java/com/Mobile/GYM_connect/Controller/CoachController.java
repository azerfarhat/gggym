package com.Mobile.GYM_connect.Controller;

import com.Mobile.GYM_connect.Models.Coach;
import com.Mobile.GYM_connect.Repository.CoachRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/coaches")
public class CoachController {

    @Autowired
    private CoachRepository coachRepository;

    // Récupérer tous les coaches (accès public)
    @GetMapping
    public ResponseEntity<List<Coach>> getAllCoaches() {
        List<Coach> coaches = coachRepository.findAll();
        return ResponseEntity.ok(coaches);
    }

    // Récupérer un coach
    @GetMapping("/{id}")
    public ResponseEntity<Coach> getCoachById(@PathVariable Long id) {
        return coachRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Créer un coach (ADMIN uniquement)
    @PostMapping
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<Coach> createCoach(@RequestBody Coach coach) {
        Coach savedCoach = coachRepository.save(coach);
        return ResponseEntity.ok(savedCoach);
    }

    // Mettre à jour un coach (ADMIN uniquement)
    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<Coach> updateCoach(@PathVariable Long id, @RequestBody Coach coachDetails) {
        return coachRepository.findById(id)
                .map(coach -> {
                    coach.setNom(coachDetails.getNom());
                    coach.setPrenom(coachDetails.getPrenom());
                    coach.setEmail(coachDetails.getEmail());
                    coach.setTelephone(coachDetails.getTelephone());
                    coach.setSexe(coachDetails.getSexe());
                    coach.setAnneeExperience(coachDetails.getAnneeExperience());
                    coach.setSpecialite(coachDetails.getSpecialite());
                    coach.setDureeDuContrat(coachDetails.getDureeDuContrat());
                    coach.setSalaire(coachDetails.getSalaire());
                    if (coachDetails.getRole() != null) {
                        coach.setRole(coachDetails.getRole());
                    }
                    return ResponseEntity.ok(coachRepository.save(coach));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // Supprimer un coach (ADMIN uniquement)
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<Void> deleteCoach(@PathVariable Long id) {
        if (!coachRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        coachRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}

