package com.Mobile.GYM_connect.Repository;

import com.Mobile.GYM_connect.Models.Coach;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CoachRepository extends JpaRepository<Coach, Long> {
    // Rechercher un coach par e-mail
    Optional<Coach> findByEmail(String email);
    
    // Récupérer tous les coaches
    java.util.List<Coach> findAll();
}

