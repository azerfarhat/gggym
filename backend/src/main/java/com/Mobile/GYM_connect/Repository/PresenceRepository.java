package com.Mobile.GYM_connect.Repository;

import com.Mobile.GYM_connect.Models.Presence;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface PresenceRepository extends JpaRepository<Presence, Long> {
    // Rechercher la présence par coach et par date
    Optional<Presence> findByCoachIdAndDate(Long coachId, LocalDate date);
    
    // Récupérer toutes les présences pour une date
    List<Presence> findByDate(LocalDate date);
    
    // Récupérer toutes les présences pour un coach
    List<Presence> findByCoachId(Long coachId);
}

