package org.example.entities;

import java.time.LocalDateTime;

public class Utilisateur {
    private int id;
    private String nom;
    private String prenom;
    private String email;
    private String motDePasse;
    private int telephone;
    private Role role;
    private Statut statut;
    private boolean estVerifie;
    private LocalDateTime dateCreation;
    private String nationalite;
    private String photoDeProfil;
    private String bio;

    // Constructeur vide
    public Utilisateur() {
    }

    // Constructeur complet
    public Utilisateur(int id, String nom, String prenom, String email, String motDePasse,
                      int telephone, Role role, Statut statut, boolean estVerifie,
                      LocalDateTime dateCreation, String nationalite, String photoDeProfil, String bio) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.motDePasse = motDePasse;
        this.telephone = telephone;
        this.role = role;
        this.statut = statut;
        this.estVerifie = estVerifie;
        this.dateCreation = dateCreation;
        this.nationalite = nationalite;
        this.photoDeProfil = photoDeProfil;
        this.bio = bio;
    }

    // Constructeur sans ID (pour l'insertion)
    public Utilisateur(String nom, String prenom, String email, String motDePasse,
                      int telephone, Role role, Statut statut, boolean estVerifie,
                      LocalDateTime dateCreation, String nationalite, String photoDeProfil, String bio) {
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.motDePasse = motDePasse;
        this.telephone = telephone;
        this.role = role;
        this.statut = statut;
        this.estVerifie = estVerifie;
        this.dateCreation = dateCreation;
        this.nationalite = nationalite;
        this.photoDeProfil = photoDeProfil;
        this.bio = bio;
    }

    // Getters et Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMotDePasse() {
        return motDePasse;
    }

    public void setMotDePasse(String motDePasse) {
        this.motDePasse = motDePasse;
    }

    public int getTelephone() {
        return telephone;
    }

    public void setTelephone(int telephone) {
        this.telephone = telephone;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public Statut getStatut() {
        return statut;
    }

    public void setStatut(Statut statut) {
        this.statut = statut;
    }

    public boolean isEstVerifie() {
        return estVerifie;
    }

    public void setEstVerifie(boolean estVerifie) {
        this.estVerifie = estVerifie;
    }

    public LocalDateTime getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(LocalDateTime dateCreation) {
        this.dateCreation = dateCreation;
    }

    public String getNationalite() {
        return nationalite;
    }

    public void setNationalite(String nationalite) {
        this.nationalite = nationalite;
    }

    public String getPhotoDeProfil() {
        return photoDeProfil;
    }

    public void setPhotoDeProfil(String photoDeProfil) {
        this.photoDeProfil = photoDeProfil;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    // Méthodes seConnecter() et seDeconnecter() comme indiqué dans le diagramme
    public void seConnecter() {
        System.out.println("Utilisateur " + nom + " " + prenom + " s'est connecté.");
    }

    public void seDeconnecter() {
        System.out.println("Utilisateur " + nom + " " + prenom + " s'est déconnecté.");
    }

    @Override
    public String toString() {
        return "Utilisateur{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", email='" + email + '\'' +
                ", role=" + role +
                ", statut=" + statut +
                '}';
    }
}