package org.example.entities;

public class AxeTransport extends Preferences {
    private String typeTransport;
    private String classe;
    private boolean accepteEscale;
    private int toleranceTemps;
    private double budgetMin;
    private double budgetMax;

    // Constructeur vide
    public AxeTransport() {
        super();
    }

    // Constructeur complet
    public AxeTransport(int id, String typeTransport, String classe, boolean accepteEscale,
                        int toleranceTemps, double budgetMin, double budgetMax, int clientId) {
        super(id, clientId);
        this.typeTransport = typeTransport;
        this.classe = classe;
        this.accepteEscale = accepteEscale;
        this.toleranceTemps = toleranceTemps;
        this.budgetMin = budgetMin;
        this.budgetMax = budgetMax;
    }

    // Constructeur sans ID
    public AxeTransport(String typeTransport, String classe, boolean accepteEscale,
                        int toleranceTemps, double budgetMin, double budgetMax, int clientId) {
        super();
        this.typeTransport = typeTransport;
        this.classe = classe;
        this.accepteEscale = accepteEscale;
        this.toleranceTemps = toleranceTemps;
        this.budgetMin = budgetMin;
        this.budgetMax = budgetMax;
        this.clientId = clientId;
    }

    // Getters et Setters
    public String getTypeTransport() {
        return typeTransport;
    }

    public void setTypeTransport(String typeTransport) {
        this.typeTransport = typeTransport;
    }

    public String getClasse() {
        return classe;
    }

    public void setClasse(String classe) {
        this.classe = classe;
    }

    public boolean isAccepteEscale() {
        return accepteEscale;
    }

    public void setAccepteEscale(boolean accepteEscale) {
        this.accepteEscale = accepteEscale;
    }

    public int getToleranceTemps() {
        return toleranceTemps;
    }

    public void setToleranceTemps(int toleranceTemps) {
        this.toleranceTemps = toleranceTemps;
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
        return "TRANSPORT";
    }

    @Override
    public String toString() {
        return "AxeTransport{" +
                "id=" + id +
                ", clientId=" + clientId +
                ", typeTransport='" + typeTransport + '\'' +
                ", classe='" + classe + '\'' +
                ", accepteEscale=" + accepteEscale +
                ", toleranceTemps=" + toleranceTemps +
                ", budgetMin=" + budgetMin +
                ", budgetMax=" + budgetMax +
                '}';
    }
}