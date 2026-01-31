package org.example.entities;

public class Activite {
    private int idActivite;
    private String nom;
    private String description;
    private String categorie;
    private String type;
    private String ville;
    private String lieu;
    private double prix;
    private int duree;  // en minutes
    private String image;

    // Constructeur vide
    public Activite() {
    }

    // Constructeur complet
    public Activite(int idActivite, String nom, String description, String categorie,
                    String type, String ville, String lieu, double prix, int duree, String image) {
        this.idActivite = idActivite;
        this.nom = nom;
        this.description = description;
        this.categorie = categorie;
        this.type = type;
        this.ville = ville;
        this.lieu = lieu;
        this.prix = prix;
        this.duree = duree;
        this.image = image;
    }

    // Constructeur sans ID (pour l'insertion)
    public Activite(String nom, String description, String categorie, String type,
                    String ville, String lieu, double prix, int duree, String image) {
        this.nom = nom;
        this.description = description;
        this.categorie = categorie;
        this.type = type;
        this.ville = ville;
        this.lieu = lieu;
        this.prix = prix;
        this.duree = duree;
        this.image = image;
    }

    // Getters et Setters
    public int getIdActivite() {
        return idActivite;
    }

    public void setIdActivite(int idActivite) {
        this.idActivite = idActivite;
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

    public String getCategorie() {
        return categorie;
    }

    public void setCategorie(String categorie) {
        this.categorie = categorie;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getVille() {
        return ville;
    }

    public void setVille(String ville) {
        this.ville = ville;
    }

    public String getLieu() {
        return lieu;
    }

    public void setLieu(String lieu) {
        this.lieu = lieu;
    }

    public double getPrix() {
        return prix;
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }

    public int getDuree() {
        return duree;
    }

    public void setDuree(int duree) {
        this.duree = duree;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    @Override
    public String toString() {
        return "Activite{" +
                "idActivite=" + idActivite +
                ", nom='" + nom + '\'' +
                ", ville='" + ville + '\'' +
                ", prix=" + prix +
                '}';
    }
}