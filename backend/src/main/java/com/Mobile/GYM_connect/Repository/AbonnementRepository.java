package com.Mobile.GYM_connect.Repository; // Adaptez le package si besoin

import com.Mobile.GYM_connect.Models.Abonnement;
import com.Mobile.GYM_connect.Controller.Enums.StatutAbonnement;
import java.time.LocalDate;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AbonnementRepository extends JpaRepository<Abonnement, Long> {

	Optional<Abonnement> findTopByClientEmailAndStatutAndDateFinGreaterThanEqualOrderByDateFinDesc(
			String email,
			StatutAbonnement statut,
			LocalDate dateFin
	);

}