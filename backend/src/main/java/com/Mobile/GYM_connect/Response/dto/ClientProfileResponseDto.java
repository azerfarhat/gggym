package com.Mobile.GYM_connect.Response.dto;

public class ClientProfileResponseDto {
    private String nom;
    private String prenom;
    private String email;
    private String telephone;
    private int age;
    private double poids;
    private double taille;
    private boolean abonnementActif;
    private String typeAbonnementNom;
    private String abonnementDateFin;

    // Constructeur
    public ClientProfileResponseDto(String nom, String prenom, String email, String telephone, int age, double poids, double taille, boolean abonnementActif, String typeAbonnementNom, String abonnementDateFin) {
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.telephone = telephone;
        this.age = age;
        this.poids = poids;
        this.taille = taille;
        this.abonnementActif = abonnementActif;
        this.typeAbonnementNom = typeAbonnementNom;
        this.abonnementDateFin = abonnementDateFin;
    }

    // Getters et Setters (Génère-les avec Alt+Insert)
    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
    public String getEmail() { return email; }
    public String getTelephone() { return telephone; }
    public int getAge() { return age; }
    public double getPoids() { return poids; }
    public double getTaille() { return taille; }
    public boolean isAbonnementActif() { return abonnementActif; }
    public String getTypeAbonnementNom() { return typeAbonnementNom; }
    public String getAbonnementDateFin() { return abonnementDateFin; }
}