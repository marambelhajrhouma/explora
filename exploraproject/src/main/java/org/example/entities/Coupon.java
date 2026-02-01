package org.example.entities;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Coupon {
    private int id;
    private String type;
    private String code;
    private LocalDateTime dateCreation;
    private LocalDate dateExpiration;
    private boolean actif;
    private double montantMinimum;
    private double valeurReduction;
    private double pourcentage;
    private int clientId; // Foreign key to Client

    // Constructeur vide
    public Coupon() {
    }

    // Constructeur complet
    public Coupon(int id, String type, String code, LocalDateTime dateCreation, 
                  LocalDate dateExpiration, boolean actif, double montantMinimum, 
                  double valeurReduction, double pourcentage, int clientId) {
        this.id = id;
        this.type = type;
        this.code = code;
        this.dateCreation = dateCreation;
        this.dateExpiration = dateExpiration;
        this.actif = actif;
        this.montantMinimum = montantMinimum;
        this.valeurReduction = valeurReduction;
        this.pourcentage = pourcentage;
        this.clientId = clientId;
    }

    // Constructeur sans ID
    public Coupon(String type, String code, LocalDateTime dateCreation, 
                  LocalDate dateExpiration, boolean actif, double montantMinimum, 
                  double valeurReduction, double pourcentage, int clientId) {
        this.type = type;
        this.code = code;
        this.dateCreation = dateCreation;
        this.dateExpiration = dateExpiration;
        this.actif = actif;
        this.montantMinimum = montantMinimum;
        this.valeurReduction = valeurReduction;
        this.pourcentage = pourcentage;
        this.clientId = clientId;
    }

    // Getters et Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public LocalDateTime getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(LocalDateTime dateCreation) {
        this.dateCreation = dateCreation;
    }

    public LocalDate getDateExpiration() {
        return dateExpiration;
    }

    public void setDateExpiration(LocalDate dateExpiration) {
        this.dateExpiration = dateExpiration;
    }

    public boolean isActif() {
        return actif;
    }

    public void setActif(boolean actif) {
        this.actif = actif;
    }

    public double getMontantMinimum() {
        return montantMinimum;
    }

    public void setMontantMinimum(double montantMinimum) {
        this.montantMinimum = montantMinimum;
    }

    public double getValeurReduction() {
        return valeurReduction;
    }

    public void setValeurReduction(double valeurReduction) {
        this.valeurReduction = valeurReduction;
    }

    public double getPourcentage() {
        return pourcentage;
    }

    public void setPourcentage(double pourcentage) {
        this.pourcentage = pourcentage;
    }

    public int getClientId() {
        return clientId;
    }

    public void setClientId(int clientId) {
        this.clientId = clientId;
    }

    // Méthodes métier
    public boolean isValide() {
        return actif && dateExpiration.isAfter(LocalDate.now());
    }

    public boolean isExpire() {
        return dateExpiration.isBefore(LocalDate.now());
    }

    public double calculerReduction(double montantCommande) {
        if (!isValide() || montantCommande < montantMinimum) {
            return 0.0;
        }

        if (pourcentage > 0) {
            return montantCommande * (pourcentage / 100);
        } else {
            return valeurReduction;
        }
    }

    public void desactiver() {
        this.actif = false;
        System.out.println("Coupon " + code + " désactivé.");
    }

    public void activer() {
        this.actif = true;
        System.out.println("Coupon " + code + " activé.");
    }

    @Override
    public String toString() {
        return "Coupon{" +
                "id=" + id +
                ", type='" + type + '\'' +
                ", code='" + code + '\'' +
                ", dateExpiration=" + dateExpiration +
                ", actif=" + actif +
                ", montantMinimum=" + montantMinimum +
                ", valeurReduction=" + valeurReduction +
                ", pourcentage=" + pourcentage +
                ", clientId=" + clientId +
                '}';
    }
}