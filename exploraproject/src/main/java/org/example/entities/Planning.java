package org.example.entities;

import java.time.LocalDate;
import java.time.LocalTime;

public class Planning {
    private int idPlanning;
    private int idActivite;
    private LocalDate dateActivite;
    private LocalTime heureDebut;
    private LocalTime heureFin;

    // Pour stocker l'activité associée
    private Activite activite;

    // Constructeur vide
    public Planning() {
    }

    // Constructeur complet
    public Planning(int idPlanning, int idActivite, LocalDate dateActivite,
                    LocalTime heureDebut, LocalTime heureFin) {
        this.idPlanning = idPlanning;
        this.idActivite = idActivite;
        this.dateActivite = dateActivite;
        this.heureDebut = heureDebut;
        this.heureFin = heureFin;
    }

    // Constructeur sans ID
    public Planning(int idActivite, LocalDate dateActivite, LocalTime heureDebut, LocalTime heureFin) {
        this.idActivite = idActivite;
        this.dateActivite = dateActivite;
        this.heureDebut = heureDebut;
        this.heureFin = heureFin;
    }

    // Getters et Setters
    public int getIdPlanning() {
        return idPlanning;
    }

    public void setIdPlanning(int idPlanning) {
        this.idPlanning = idPlanning;
    }

    public int getIdActivite() {
        return idActivite;
    }

    public void setIdActivite(int idActivite) {
        this.idActivite = idActivite;
    }

    public LocalDate getDateActivite() {
        return dateActivite;
    }

    public void setDateActivite(LocalDate dateActivite) {
        this.dateActivite = dateActivite;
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

    public Activite getActivite() {
        return activite;
    }

    public void setActivite(Activite activite) {
        this.activite = activite;
    }

    @Override
    public String toString() {
        return "Planning{" +
                "idPlanning=" + idPlanning +
                ", dateActivite=" + dateActivite +
                ", heureDebut=" + heureDebut +
                ", heureFin=" + heureFin +
                '}';
    }
}