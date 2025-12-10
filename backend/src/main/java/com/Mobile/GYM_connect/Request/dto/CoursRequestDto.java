package com.Mobile.GYM_connect.Request.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

// DTO pour créer ou modifier un cours
public class CoursRequestDto {
    
    @NotBlank(message = "Le nom du cours est requis")
    private String nom;
    
    private String description;
    
    @NotNull(message = "La date et l'heure de début sont requises")
    private LocalDateTime dateHeureDebut;
    
    @NotNull(message = "La date et l'heure de fin sont requises")
    private LocalDateTime dateHeureFin;
    
    @NotNull(message = "L'identifiant du coach est requis")
    private Long coachId;
    
    @NotNull(message = "L'identifiant de la salle est requis")
    private Long salleId;

    // Constructors
    public CoursRequestDto() {}

    public CoursRequestDto(String nom, String description, LocalDateTime dateHeureDebut, 
                          LocalDateTime dateHeureFin, Long coachId, Long salleId) {
        this.nom = nom;
        this.description = description;
        this.dateHeureDebut = dateHeureDebut;
        this.dateHeureFin = dateHeureFin;
        this.coachId = coachId;
        this.salleId = salleId;
    }

    // Getters and Setters
    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getDateHeureDebut() {
        return dateHeureDebut;
    }

    public void setDateHeureDebut(LocalDateTime dateHeureDebut) {
        this.dateHeureDebut = dateHeureDebut;
    }

    public LocalDateTime getDateHeureFin() {
        return dateHeureFin;
    }

    public void setDateHeureFin(LocalDateTime dateHeureFin) {
        this.dateHeureFin = dateHeureFin;
    }

    public Long getCoachId() {
        return coachId;
    }

    public void setCoachId(Long coachId) {
        this.coachId = coachId;
    }

    public Long getSalleId() {
        return salleId;
    }

    public void setSalleId(Long salleId) {
        this.salleId = salleId;
    }
}

