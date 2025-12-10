package com.Mobile.GYM_connect.Models;

import jakarta.persistence.*;
import java.time.LocalTime;

@Entity
@Table(name = "heures_travail")
public class HeureTravail {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String jourSemaine; // LUNDI, MARDI, etc.
    private LocalTime heureDebut;
    private LocalTime heureFin;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "coach_id", nullable = false)
    private Coach coach;
    
    public HeureTravail() {}
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getJourSemaine() {
        return jourSemaine;
    }
    
    public void setJourSemaine(String jourSemaine) {
        this.jourSemaine = jourSemaine;
    }
    
    public LocalTime getHeureDebut() {
        return heureDebut;
    }
    
    public void setHeureDebut(LocalTime heureDebut) {
        this.heureDebut = heureDebut;
    }
    
    public LocalTime getHeureFin() {
        return heureFin;
    }
    
    public void setHeureFin(LocalTime heureFin) {
        this.heureFin = heureFin;
    }
    
    public Coach getCoach() {
        return coach;
    }
    
    public void setCoach(Coach coach) {
        this.coach = coach;
    }
}

