package org.example.entities;

public class AxeActivite extends Preferences {
    private String typesActivite;
    private String niveau;
    private boolean avecGuide;
    private boolean avecGroupe;
    private double budgetMin;
    private double budgetMax;

    // Constructeur vide
    public AxeActivite() {
        super();
    }

    // Constructeur complet
    public AxeActivite(int id, String typesActivite, String niveau, boolean avecGuide,
                       boolean avecGroupe, double budgetMin, double budgetMax, int clientId) {
        super(id, clientId);
        this.typesActivite = typesActivite;
        this.niveau = niveau;
        this.avecGuide = avecGuide;
        this.avecGroupe = avecGroupe;
        this.budgetMin = budgetMin;
        this.budgetMax = budgetMax;
    }

    // Constructeur sans ID
    public AxeActivite(String typesActivite, String niveau, boolean avecGuide,
                       boolean avecGroupe, double budgetMin, double budgetMax, int clientId) {
        super();
        this.typesActivite = typesActivite;
        this.niveau = niveau;
        this.avecGuide = avecGuide;
        this.avecGroupe = avecGroupe;
        this.budgetMin = budgetMin;
        this.budgetMax = budgetMax;
        this.clientId = clientId;
    }

    // Getters et Setters
    public String getTypesActivite() {
        return typesActivite;
    }

    public void setTypesActivite(String typesActivite) {
        this.typesActivite = typesActivite;
    }

    public String getNiveau() {
        return niveau;
    }

    public void setNiveau(String niveau) {
        this.niveau = niveau;
    }

    public boolean isAvecGuide() {
        return avecGuide;
    }

    public void setAvecGuide(boolean avecGuide) {
        this.avecGuide = avecGuide;
    }

    public boolean isAvecGroupe() {
        return avecGroupe;
    }

    public void setAvecGroupe(boolean avecGroupe) {
        this.avecGroupe = avecGroupe;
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
        return "ACTIVITE";
    }

    @Override
    public String toString() {
        return "AxeActivite{" +
                "id=" + id +
                ", clientId=" + clientId +
                ", typesActivite='" + typesActivite + '\'' +
                ", niveau='" + niveau + '\'' +
                ", avecGuide=" + avecGuide +
                ", avecGroupe=" + avecGroupe +
                ", budgetMin=" + budgetMin +
                ", budgetMax=" + budgetMax +
                '}';
    }
}