package com.esprit.transport.model;

import java.time.LocalDate;

public class Billet {

    private int id;
    private int transportId;
    private int userId;
    private int voyageId;
    private int nombrePlaces;
    private double prixTotal;
    private LocalDate dateReservation;
    private String statut;

    public Billet() {}

    public Billet(int id, int transportId, int userId, int voyageId, int nombrePlaces,
                  double prixTotal, LocalDate dateReservation, String statut) {
        this.id = id;
        this.transportId = transportId;
        this.userId = userId;
        this.voyageId = voyageId;
        this.nombrePlaces = nombrePlaces;
        this.prixTotal = prixTotal;
        this.dateReservation = dateReservation;
        this.statut = statut;
    }

    // Getters et setters pour tous les champs
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getTransportId() { return transportId; }
    public void setTransportId(int transportId) { this.transportId = transportId; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public int getVoyageId() { return voyageId; }
    public void setVoyageId(int voyageId) { this.voyageId = voyageId; }

    public int getNombrePlaces() { return nombrePlaces; }
    public void setNombrePlaces(int nombrePlaces) { this.nombrePlaces = nombrePlaces; }

    public double getPrixTotal() { return prixTotal; }
    public void setPrixTotal(double prixTotal) { this.prixTotal = prixTotal; }

    public LocalDate getDateReservation() { return dateReservation; }
    public void setDateReservation(LocalDate dateReservation) { this.dateReservation = dateReservation; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }
}
