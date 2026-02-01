package org.example.entities;

import java.time.LocalDateTime;

public class Client extends Utilisateur {
    private String paysResidence;
    private String ville;
    private String adresse;
    private int scoreFidelite;
    private Badge badge;

    // Constructeur vide
    public Client() {
        super();
    }

    // Constructeur complet
    public Client(int id, String nom, String prenom, String email, String motDePasse,
                  int telephone, Role role, Statut statut, boolean estVerifie,
                  LocalDateTime dateCreation, String nationalite, String photoDeProfil, 
                  String bio, String paysResidence, String ville, String adresse, 
                  int scoreFidelite, Badge badge) {
        super(id, nom, prenom, email, motDePasse, telephone, role, statut, 
              estVerifie, dateCreation, nationalite, photoDeProfil, bio);
        this.paysResidence = paysResidence;
        this.ville = ville;
        this.adresse = adresse;
        this.scoreFidelite = scoreFidelite;
        this.badge = badge;
    }

    // Constructeur sans ID
    public Client(String nom, String prenom, String email, String motDePasse,
                  int telephone, Role role, Statut statut, boolean estVerifie,
                  LocalDateTime dateCreation, String nationalite, String photoDeProfil, 
                  String bio, String paysResidence, String ville, String adresse, 
                  int scoreFidelite, Badge badge) {
        super(nom, prenom, email, motDePasse, telephone, role, statut, 
              estVerifie, dateCreation, nationalite, photoDeProfil, bio);
        this.paysResidence = paysResidence;
        this.ville = ville;
        this.adresse = adresse;
        this.scoreFidelite = scoreFidelite;
        this.badge = badge;
    }

    // Getters et Setters
    public String getPaysResidence() {
        return paysResidence;
    }

    public void setPaysResidence(String paysResidence) {
        this.paysResidence = paysResidence;
    }

    public String getVille() {
        return ville;
    }

    public void setVille(String ville) {
        this.ville = ville;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public int getScoreFidelite() {
        return scoreFidelite;
    }

    public void setScoreFidelite(int scoreFidelite) {
        this.scoreFidelite = scoreFidelite;
    }

    public Badge getBadge() {
        return badge;
    }

    public void setBadge(Badge badge) {
        this.badge = badge;
    }

    // Méthodes spécifiques au client
    public void reserverVoyage() {
        System.out.println("Client " + getNom() + " réserve un voyage.");
    }

    public void consulterHistorique() {
        System.out.println("Client " + getNom() + " consulte son historique.");
    }

    public void laisserAvis() {
        System.out.println("Client " + getNom() + " laisse un avis.");
    }

    public void gagnerPoints(int points) {
        this.scoreFidelite += points;
        System.out.println("Client " + getNom() + " gagne " + points + " points de fidélité.");
        mettreAJourBadge();
    }

    private void mettreAJourBadge() {
        if (scoreFidelite >= 10000) {
            this.badge = Badge.DIAMANT;
        } else if (scoreFidelite >= 5000) {
            this.badge = Badge.PLATINE;
        } else if (scoreFidelite >= 2000) {
            this.badge = Badge.OR;
        } else if (scoreFidelite >= 500) {
            this.badge = Badge.ARGENT;
        } else {
            this.badge = Badge.BRONZE;
        }
    }

    @Override
    public String toString() {
        return "Client{" +
                "id=" + getId() +
                ", nom='" + getNom() + '\'' +
                ", prenom='" + getPrenom() + '\'' +
                ", email='" + getEmail() + '\'' +
                ", ville='" + ville + '\'' +
                ", scoreFidelite=" + scoreFidelite +
                ", badge=" + badge +
                ", role=" + getRole() +
                ", statut=" + getStatut() +
                '}';
    }
}