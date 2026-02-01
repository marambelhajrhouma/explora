package org.example.entities;

import java.time.LocalDateTime;

public class Agent extends Utilisateur {
    private int matricule;
    private String agence;
    private Domaine domaine;
    private int telephoneEntreprise;
    private String emailProfessionnel;
    private String adresse;
    private String pays;
    private Statut statut;

    // Constructeur vide
    public Agent() {
        super();
    }

    // Constructeur complet
    public Agent(int id, String nom, String prenom, String email, String motDePasse,
                 int telephone, Role role, Statut statutUtilisateur, boolean estVerifie,
                 LocalDateTime dateCreation, String nationalite, String photoDeProfil, 
                 String bio, int matricule, String agence, Domaine domaine, 
                 int telephoneEntreprise, String emailProfessionnel, String adresse, 
                 String pays, Statut statut) {
        super(id, nom, prenom, email, motDePasse, telephone, role, statutUtilisateur, 
              estVerifie, dateCreation, nationalite, photoDeProfil, bio);
        this.matricule = matricule;
        this.agence = agence;
        this.domaine = domaine;
        this.telephoneEntreprise = telephoneEntreprise;
        this.emailProfessionnel = emailProfessionnel;
        this.adresse = adresse;
        this.pays = pays;
        this.statut = statut;
    }

    // Constructeur sans ID
    public Agent(String nom, String prenom, String email, String motDePasse,
                 int telephone, Role role, Statut statutUtilisateur, boolean estVerifie,
                 LocalDateTime dateCreation, String nationalite, String photoDeProfil, 
                 String bio, int matricule, String agence, Domaine domaine, 
                 int telephoneEntreprise, String emailProfessionnel, String adresse, 
                 String pays, Statut statut) {
        super(nom, prenom, email, motDePasse, telephone, role, statutUtilisateur, 
              estVerifie, dateCreation, nationalite, photoDeProfil, bio);
        this.matricule = matricule;
        this.agence = agence;
        this.domaine = domaine;
        this.telephoneEntreprise = telephoneEntreprise;
        this.emailProfessionnel = emailProfessionnel;
        this.adresse = adresse;
        this.pays = pays;
        this.statut = statut;
    }

    // Getters et Setters
    public int getMatricule() {
        return matricule;
    }

    public void setMatricule(int matricule) {
        this.matricule = matricule;
    }

    public String getAgence() {
        return agence;
    }

    public void setAgence(String agence) {
        this.agence = agence;
    }

    public Domaine getDomaine() {
        return domaine;
    }

    public void setDomaine(Domaine domaine) {
        this.domaine = domaine;
    }

    public int getTelephoneEntreprise() {
        return telephoneEntreprise;
    }

    public void setTelephoneEntreprise(int telephoneEntreprise) {
        this.telephoneEntreprise = telephoneEntreprise;
    }

    public String getEmailProfessionnel() {
        return emailProfessionnel;
    }

    public void setEmailProfessionnel(String emailProfessionnel) {
        this.emailProfessionnel = emailProfessionnel;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getPays() {
        return pays;
    }

    public void setPays(String pays) {
        this.pays = pays;
    }

    @Override
    public Statut getStatut() {
        return statut;
    }

    @Override
    public void setStatut(Statut statut) {
        this.statut = statut;
    }

    // Méthodes spécifiques à l'agent
    public void gererReservations() {
        System.out.println("Agent " + getNom() + " (matricule: " + matricule + ") gère les réservations.");
    }

    public void conseillerClients() {
        System.out.println("Agent " + getNom() + " conseille les clients dans le domaine " + domaine + ".");
    }

    public void traiterDemandes() {
        System.out.println("Agent " + getNom() + " traite les demandes clients.");
    }

    public void genererDevis() {
        System.out.println("Agent " + getNom() + " génère un devis pour un client.");
    }

    @Override
    public String toString() {
        return "Agent{" +
                "id=" + getId() +
                ", nom='" + getNom() + '\'' +
                ", prenom='" + getPrenom() + '\'' +
                ", email='" + getEmail() + '\'' +
                ", matricule=" + matricule +
                ", agence='" + agence + '\'' +
                ", domaine=" + domaine +
                ", emailProfessionnel='" + emailProfessionnel + '\'' +
                ", pays='" + pays + '\'' +
                ", role=" + getRole() +
                ", statut=" + statut +
                '}';
    }
}