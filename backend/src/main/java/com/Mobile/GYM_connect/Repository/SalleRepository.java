package com.Mobile.GYM_connect.Repository;

import com.Mobile.GYM_connect.Models.Salle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SalleRepository extends JpaRepository<Salle, Long> {
    // Récupérer toutes les salles
    java.util.List<Salle> findAll();
}

