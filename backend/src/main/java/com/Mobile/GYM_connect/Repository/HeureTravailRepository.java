package com.Mobile.GYM_connect.Repository;

import com.Mobile.GYM_connect.Models.HeureTravail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HeureTravailRepository extends JpaRepository<HeureTravail, Long> {
    // Récupérer toutes les heures de travail d'un coach
    List<HeureTravail> findByCoachId(Long coachId);
    
    // Récupérer les heures de travail par coach et par jour
    List<HeureTravail> findByCoachIdAndJourSemaine(Long coachId, String jourSemaine);
}

