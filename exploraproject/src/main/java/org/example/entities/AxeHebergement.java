package org.example.entities;

public class AxeHebergement extends Preferences {
    private String typeHebergement;
    private String categorieHotel;
    private int nombreDeChambre;
    private boolean accepteColocation;
    private String services;
    private double budgetMin;
    private double budgetMax;

    // Constructeur vide
    public AxeHebergement() {
        super();
    }

    // Constructeur complet
    public AxeHebergement(int id, String typeHebergement, String categorieHotel, int nombreDeChambre,
                          boolean accepteColocation, String services, double budgetMin, double budgetMax, int clientId) {
        super(id, clientId);
        this.typeHebergement = typeHebergement;
        this.categorieHotel = categorieHotel;
        this.nombreDeChambre = nombreDeChambre;
        this.accepteColocation = accepteColocation;
        this.services = services;
        this.budgetMin = budgetMin;
        this.budgetMax = budgetMax;
    }

    // Constructeur sans ID
    public AxeHebergement(String typeHebergement, String categorieHotel, int nombreDeChambre,
                          boolean accepteColocation, String services, double budgetMin, double budgetMax, int clientId) {
        super();
        this.typeHebergement = typeHebergement;
        this.categorieHotel = categorieHotel;
        this.nombreDeChambre = nombreDeChambre;
        this.accepteColocation = accepteColocation;
        this.services = services;
        this.budgetMin = budgetMin;
        this.budgetMax = budgetMax;
        this.clientId = clientId;
    }

    // Getters et Setters
    public String getTypeHebergement() {
        return typeHebergement;
    }

    public void setTypeHebergement(String typeHebergement) {
        this.typeHebergement = typeHebergement;
    }

    public String getCategorieHotel() {
        return categorieHotel;
    }

    public void setCategorieHotel(String categorieHotel) {
        this.categorieHotel = categorieHotel;
    }

    public int getNombreDeChambre() {
        return nombreDeChambre;
    }

    public void setNombreDeChambre(int nombreDeChambre) {
        this.nombreDeChambre = nombreDeChambre;
    }

    public boolean isAccepteColocation() {
        return accepteColocation;
    }

    public void setAccepteColocation(boolean accepteColocation) {
        this.accepteColocation = accepteColocation;
    }

    public String getServices() {
        return services;
    }

    public void setServices(String services) {
        this.services = services;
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
        return "HEBERGEMENT";
    }

    @Override
    public String toString() {
        return "AxeHebergement{" +
                "id=" + id +
                ", clientId=" + clientId +
                ", typeHebergement='" + typeHebergement + '\'' +
                ", categorieHotel='" + categorieHotel + '\'' +
                ", nombreDeChambre=" + nombreDeChambre +
                ", accepteColocation=" + accepteColocation +
                ", budgetMin=" + budgetMin +
                ", budgetMax=" + budgetMax +
                '}';
    }
}