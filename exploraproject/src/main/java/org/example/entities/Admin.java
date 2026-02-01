package org.example.entities;

import java.time.LocalDateTime;

public class Admin extends Utilisateur {
    private String type;

    // Constructeur vide
    public Admin() {
        super();
    }

    // Constructeur complet
    public Admin(int id, String nom, String prenom, String email, String motDePasse,
                 int telephone, Role role, Statut statut, boolean estVerifie,
                 LocalDateTime dateCreation, String nationalite, String photoDeProfil, 
                 String bio, String type) {
        super(id, nom, prenom, email, motDePasse, telephone, role, statut, 
              estVerifie, dateCreation, nationalite, photoDeProfil, bio);
        this.type = type;
    }

    // Constructeur sans ID
    public Admin(String nom, String prenom, String email, String motDePasse,
                 int telephone, Role role, Statut statut, boolean estVerifie,
                 LocalDateTime dateCreation, String nationalite, String photoDeProfil, 
                 String bio, String type) {
        super(nom, prenom, email, motDePasse, telephone, role, statut, 
              estVerifie, dateCreation, nationalite, photoDeProfil, bio);
        this.type = type;
    }

    // Getter et Setter
    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    // Méthodes spécifiques à l'admin
    public void gererUtilisateurs() {
        System.out.println("Admin " + getNom() + " gère les utilisateurs.");
    }

    public void modererContenu() {
        System.out.println("Admin " + getNom() + " modère le contenu.");
    }

    public void genererRapports() {
        System.out.println("Admin " + getNom() + " génère des rapports.");
    }

    @Override
    public String toString() {
        return "Admin{" +
                "id=" + getId() +
                ", nom='" + getNom() + '\'' +
                ", prenom='" + getPrenom() + '\'' +
                ", email='" + getEmail() + '\'' +
                ", type='" + type + '\'' +
                ", role=" + getRole() +
                ", statut=" + getStatut() +
                '}';
    }
}