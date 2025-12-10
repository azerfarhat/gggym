package com.Mobile.GYM_connect.Response.dto;

import java.time.LocalDateTime;

// DTO pour exposer les informations d'un cours
public class CoursResponseDto {
    private Long id;
    private String nom;
    private String description;
    private LocalDateTime dateHeureDebut;
    private LocalDateTime dateHeureFin;
    private Long coachId;
    private String coachNom;
    private String coachPrenom;
    private Long salleId;
    private String salleNom;
    private Integer capaciteSalle;

    public CoursResponseDto() {}

    public CoursResponseDto(Long id, String nom, String description, LocalDateTime dateHeureDebut,
                           LocalDateTime dateHeureFin, Long coachId, String coachNom, String coachPrenom,
                           Long salleId, String salleNom, Integer capaciteSalle) {
        this.id = id;
        this.nom = nom;
        this.description = description;
        this.dateHeureDebut = dateHeureDebut;
        this.dateHeureFin = dateHeureFin;
        this.coachId = coachId;
        this.coachNom = coachNom;
        this.coachPrenom = coachPrenom;
        this.salleId = salleId;
        this.salleNom = salleNom;
        this.capaciteSalle = capaciteSalle;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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

    public String getCoachNom() {
        return coachNom;
    }

    public void setCoachNom(String coachNom) {
        this.coachNom = coachNom;
    }

    public String getCoachPrenom() {
        return coachPrenom;
    }

    public void setCoachPrenom(String coachPrenom) {
        this.coachPrenom = coachPrenom;
    }

    public Long getSalleId() {
        return salleId;
    }

    public void setSalleId(Long salleId) {
        this.salleId = salleId;
    }

    public String getSalleNom() {
        return salleNom;
    }

    public void setSalleNom(String salleNom) {
        this.salleNom = salleNom;
    }

    public Integer getCapaciteSalle() {
        return capaciteSalle;
    }

    public void setCapaciteSalle(Integer capaciteSalle) {
        this.capaciteSalle = capaciteSalle;
    }
}

