package org.example.entities;

public class AxeVoyage extends Preferences {
    private String typesVoyages;
    private String destinations;
    private String saisonsPreferees;
    private int duree;
    private double budgetMin;
    private double budgetMax;

    // Constructeur vide
    public AxeVoyage() {
        super();
    }

    // Constructeur complet
    public AxeVoyage(int id, String typesVoyages, String destinations, String saisonsPreferees,
                     int duree, double budgetMin, double budgetMax, int clientId) {
        super(id, clientId);
        this.typesVoyages = typesVoyages;
        this.destinations = destinations;
        this.saisonsPreferees = saisonsPreferees;
        this.duree = duree;
        this.budgetMin = budgetMin;
        this.budgetMax = budgetMax;
    }

    // Constructeur sans ID
    public AxeVoyage(String typesVoyages, String destinations, String saisonsPreferees,
                     int duree, double budgetMin, double budgetMax, int clientId) {
        super();
        this.typesVoyages = typesVoyages;
        this.destinations = destinations;
        this.saisonsPreferees = saisonsPreferees;
        this.duree = duree;
        this.budgetMin = budgetMin;
        this.budgetMax = budgetMax;
        this.clientId = clientId;
    }

    // Getters et Setters
    public String getTypesVoyages() {
        return typesVoyages;
    }

    public void setTypesVoyages(String typesVoyages) {
        this.typesVoyages = typesVoyages;
    }

    public String getDestinations() {
        return destinations;
    }

    public void setDestinations(String destinations) {
        this.destinations = destinations;
    }

    public String getSaisonsPreferees() {
        return saisonsPreferees;
    }

    public void setSaisonsPreferees(String saisonsPreferees) {
        this.saisonsPreferees = saisonsPreferees;
    }

    public int getDuree() {
        return duree;
    }

    public void setDuree(int duree) {
        this.duree = duree;
    }

    public double getBudgetMin() {
        return budgetMin;
    }

    public void setBudgetMin(double budgetMin) {
        this.budgetMin = budgetMin;
    }

    public double getBudgetMax() {
        return budgetMax;
    }

    public void setBudgetMax(double budgetMax) {
        this.budgetMax = budgetMax;
    }

    @Override
    public String getType() {
        return "VOYAGE";
    }

    @Override
    public String toString() {
        return "AxeVoyage{" +
                "id=" + id +
                ", clientId=" + clientId +
                ", typesVoyages='" + typesVoyages + '\'' +
                ", destinations='" + destinations + '\'' +
                ", duree=" + duree +
                ", budgetMin=" + budgetMin +
                ", budgetMax=" + budgetMax +
                '}';
    }
}