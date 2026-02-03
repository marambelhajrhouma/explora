package com.esprit.transport.model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Transport {

    private int id;
    private String type;              // AVION, TRAIN, BUS, VOITURE, TAXI
    private String categorie;         // PRE_VOYAGE, EN_COURS
    private String origine;
    private String destination;

    // Dates et heures
    private LocalDate dateDepart;
    private LocalDate dateArrivee;
    private LocalTime heureDepart;
    private LocalTime heureArrivee;

    // Tarification
    private double prix;
    private int placesDisponibles;

    // Informations complémentaires
    private String compagnie;         // Air France, SNCF, etc.
    private String numeroVol;         // optionnel

    // Constructeur vide
    public Transport() {}

    // Constructeur complet
    public Transport(int id, String type, String categorie, String origine,
                     String destination, LocalDate dateDepart, LocalDate dateArrivee,
                     LocalTime heureDepart, LocalTime heureArrivee,
                     double prix, int placesDisponibles, String compagnie, String numeroVol) {
        this.id = id;
        this.type = type;
        this.categorie = categorie;
        this.origine = origine;
        this.destination = destination;
        this.dateDepart = dateDepart;
        this.dateArrivee = dateArrivee;
        this.heureDepart = heureDepart;
        this.heureArrivee = heureArrivee;
        this.prix = prix;
        this.placesDisponibles = placesDisponibles;
        this.compagnie = compagnie;
        this.numeroVol = numeroVol;
    }

    // Getters et Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getCategorie() { return categorie; }
    public void setCategorie(String categorie) { this.categorie = categorie; }

    public String getOrigine() { return origine; }
    public void setOrigine(String origine) { this.origine = origine; }

    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }

    public LocalDate getDateDepart() { return dateDepart; }
    public void setDateDepart(LocalDate dateDepart) { this.dateDepart = dateDepart; }

    public LocalDate getDateArrivee() { return dateArrivee; }
    public void setDateArrivee(LocalDate dateArrivee) { this.dateArrivee = dateArrivee; }

    public LocalTime getHeureDepart() { return heureDepart; }
    public void setHeureDepart(LocalTime heureDepart) { this.heureDepart = heureDepart; }

    public LocalTime getHeureArrivee() { return heureArrivee; }
    public void setHeureArrivee(LocalTime heureArrivee) { this.heureArrivee = heureArrivee; }

    public double getPrix() { return prix; }
    public void setPrix(double prix) { this.prix = prix; }

    public int getPlacesDisponibles() { return placesDisponibles; }
    public void setPlacesDisponibles(int placesDisponibles) {
        this.placesDisponibles = placesDisponibles;
    }

    public String getCompagnie() { return compagnie; }
    public void setCompagnie(String compagnie) { this.compagnie = compagnie; }

    public String getNumeroVol() { return numeroVol; }
    public void setNumeroVol(String numeroVol) { this.numeroVol = numeroVol; }

    @Override
    public String toString() {
        return "Transport{" +
                "id=" + id +
                ", type='" + type + '\'' +
                ", categorie='" + categorie + '\'' +
                ", origine='" + origine + '\'' +
                ", destination='" + destination + '\'' +
                ", dateDepart=" + dateDepart +
                ", prix=" + prix +
                ", placesDisponibles=" + placesDisponibles +
                '}';
    }
}