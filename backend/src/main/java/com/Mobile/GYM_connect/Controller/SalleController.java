package com.Mobile.GYM_connect.Controller;

import com.Mobile.GYM_connect.Models.Salle;
import com.Mobile.GYM_connect.Repository.SalleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/salles")
public class SalleController {

    @Autowired
    private SalleRepository salleRepository;

    // Récupérer toutes les salles (accessible à tous)
    @GetMapping
    public ResponseEntity<List<Salle>> getAllSalles() {
        List<Salle> salles = salleRepository.findAll();
        return ResponseEntity.ok(salles);
    }

    // Récupérer une salle par id
    @GetMapping("/{id}")
    public ResponseEntity<Salle> getSalleById(@PathVariable Long id) {
        return salleRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Créer une nouvelle salle (Admin uniquement)
    @PostMapping
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<Salle> createSalle(@RequestBody Salle salle) {
        Salle savedSalle = salleRepository.save(salle);
        return ResponseEntity.ok(savedSalle);
    }

    // Mettre à jour une salle (Admin uniquement)
    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<Salle> updateSalle(@PathVariable Long id, @RequestBody Salle salleDetails) {
        return salleRepository.findById(id)
                .map(salle -> {
                    salle.setNom(salleDetails.getNom());
                    salle.setCapacite(salleDetails.getCapacite());
                    return ResponseEntity.ok(salleRepository.save(salle));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // Supprimer une salle (Admin uniquement)
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<Void> deleteSalle(@PathVariable Long id) {
        if (!salleRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        salleRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}

