package com.Mobile.GYM_connect.Repository;

import com.Mobile.GYM_connect.Models.Cours;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CoursRepository extends JpaRepository<Cours, Long> {
    // Récupérer tous les cours
    List<Cours> findAll();
    
    // Récupérer les cours par coach
    List<Cours> findByCoachId(Long coachId);
}

