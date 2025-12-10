package com.Mobile.GYM_connect.Controller;

import com.Mobile.GYM_connect.Models.Cours;
import com.Mobile.GYM_connect.Models.Coach;
import com.Mobile.GYM_connect.Models.Salle;
import com.Mobile.GYM_connect.Repository.CoursRepository;
import com.Mobile.GYM_connect.Repository.CoachRepository;
import com.Mobile.GYM_connect.Repository.SalleRepository;
import com.Mobile.GYM_connect.Request.dto.CoursRequestDto;
import com.Mobile.GYM_connect.Response.dto.CoursResponseDto;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/cours")
public class CoursController {

    @Autowired
    private CoursRepository coursRepository;

    @Autowired
    private CoachRepository coachRepository;

    @Autowired
    private SalleRepository salleRepository;

    // Créer un cours (Admin uniquement)
    @PostMapping
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<CoursResponseDto> createCours(@Valid @RequestBody CoursRequestDto dto) {
        // Recherche du coach
        Coach coach = coachRepository.findById(dto.getCoachId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, 
                    "Coach introuvable"));

        // Recherche de la salle
        Salle salle = salleRepository.findById(dto.getSalleId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, 
                    "Salle introuvable"));

        // Création de l'entité cours
        Cours cours = new Cours();
        cours.setNom(dto.getNom());
        cours.setDescription(dto.getDescription());
        cours.setDateHeureDebut(dto.getDateHeureDebut());
        cours.setDateHeureFin(dto.getDateHeureFin());
        cours.setCoach(coach);
        cours.setSalle(salle);

        Cours savedCours = coursRepository.save(cours);

        // Construction du DTO de réponse
        CoursResponseDto response = new CoursResponseDto(
                savedCours.getId(),
                savedCours.getNom(),
                savedCours.getDescription(),
                savedCours.getDateHeureDebut(),
                savedCours.getDateHeureFin(),
                savedCours.getCoach().getId(),
                savedCours.getCoach().getNom(),
                savedCours.getCoach().getPrenom(),
                savedCours.getSalle().getId(),
                savedCours.getSalle().getNom(),
                savedCours.getSalle().getCapacite()
        );

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // Récupérer tous les cours
    @GetMapping
    public ResponseEntity<List<CoursResponseDto>> getAllCours() {
        List<Cours> coursList = coursRepository.findAll();
        
        List<CoursResponseDto> responseList = coursList.stream()
                .map(cours -> new CoursResponseDto(
                        cours.getId(),
                        cours.getNom(),
                        cours.getDescription(),
                        cours.getDateHeureDebut(),
                        cours.getDateHeureFin(),
                        cours.getCoach().getId(),
                        cours.getCoach().getNom(),
                        cours.getCoach().getPrenom(),
                        cours.getSalle().getId(),
                        cours.getSalle().getNom(),
                        cours.getSalle().getCapacite()
                ))
                .collect(Collectors.toList());

        return ResponseEntity.ok(responseList);
    }

    // Récupérer un cours par id
    @GetMapping("/{id}")
    public ResponseEntity<CoursResponseDto> getCoursById(@PathVariable Long id) {
        Cours cours = coursRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, 
                    "Cours introuvable"));

        CoursResponseDto response = new CoursResponseDto(
                cours.getId(),
                cours.getNom(),
                cours.getDescription(),
                cours.getDateHeureDebut(),
                cours.getDateHeureFin(),
                cours.getCoach().getId(),
                cours.getCoach().getNom(),
                cours.getCoach().getPrenom(),
                cours.getSalle().getId(),
                cours.getSalle().getNom(),
                cours.getSalle().getCapacite()
        );

        return ResponseEntity.ok(response);
    }

    // Mettre à jour un cours (Admin uniquement)
    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<CoursResponseDto> updateCours(@PathVariable Long id, 
                                                        @Valid @RequestBody CoursRequestDto dto) {
        Cours cours = coursRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, 
                    "Cours introuvable"));

        // Mettre à jour le coach si différent
        if (dto.getCoachId() != null && !dto.getCoachId().equals(cours.getCoach().getId())) {
            Coach coach = coachRepository.findById(dto.getCoachId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, 
                        "Coach introuvable"));
            cours.setCoach(coach);
        }

        // Mettre à jour la salle si différente
        if (dto.getSalleId() != null && !dto.getSalleId().equals(cours.getSalle().getId())) {
            Salle salle = salleRepository.findById(dto.getSalleId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, 
                        "Salle introuvable"));
            cours.setSalle(salle);
        }

        // Mise à jour des autres données
        cours.setNom(dto.getNom());
        cours.setDescription(dto.getDescription());
        cours.setDateHeureDebut(dto.getDateHeureDebut());
        cours.setDateHeureFin(dto.getDateHeureFin());

        Cours updatedCours = coursRepository.save(cours);

        CoursResponseDto response = new CoursResponseDto(
                updatedCours.getId(),
                updatedCours.getNom(),
                updatedCours.getDescription(),
                updatedCours.getDateHeureDebut(),
                updatedCours.getDateHeureFin(),
                updatedCours.getCoach().getId(),
                updatedCours.getCoach().getNom(),
                updatedCours.getCoach().getPrenom(),
                updatedCours.getSalle().getId(),
                updatedCours.getSalle().getNom(),
                updatedCours.getSalle().getCapacite()
        );

        return ResponseEntity.ok(response);
    }

    // Supprimer un cours (Admin uniquement)
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<Void> deleteCours(@PathVariable Long id) {
        if (!coursRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        coursRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}

