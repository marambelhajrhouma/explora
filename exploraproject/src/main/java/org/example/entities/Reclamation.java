package org.example.entities;

import java.time.LocalDateTime;

public class Reclamation {
    private int id;
    private LocalDateTime dateCreation;
    private LocalDateTime dateCloture;
    private StatutReclamation statut;
    private PrioriteReclamation priorite;
    private TypeReclamation type;
    private String description;
    private int clientId; // Foreign key to Client

    // Constructeur vide
    public Reclamation() {
    }

    // Constructeur complet
    public Reclamation(int id, LocalDateTime dateCreation, LocalDateTime dateCloture, 
                      StatutReclamation statut, PrioriteReclamation priorite, 
                      TypeReclamation type, String description, int clientId) {
        this.id = id;
        this.dateCreation = dateCreation;
        this.dateCloture = dateCloture;
        this.statut = statut;
        this.priorite = priorite;
        this.type = type;
        this.description = description;
        this.clientId = clientId;
    }

    // Constructeur sans ID
    public Reclamation(LocalDateTime dateCreation, LocalDateTime dateCloture, 
                      StatutReclamation statut, PrioriteReclamation priorite, 
                      TypeReclamation type, String description, int clientId) {
        this.dateCreation = dateCreation;
        this.dateCloture = dateCloture;
        this.statut = statut;
        this.priorite = priorite;
        this.type = type;
        this.description = description;
        this.clientId = clientId;
    }

    // Constructeur pour nouvelle réclamation
    public Reclamation(TypeReclamation type, String description, PrioriteReclamation priorite, int clientId) {
        this.dateCreation = LocalDateTime.now();
        this.statut = StatutReclamation.OUVERTE;
        this.priorite = priorite;
        this.type = type;
        this.description = description;
        this.clientId = clientId;
    }

    // Getters et Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDateTime getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(LocalDateTime dateCreation) {
        this.dateCreation = dateCreation;
    }

    public LocalDateTime getDateCloture() {
        return dateCloture;
    }

    public void setDateCloture(LocalDateTime dateCloture) {
        this.dateCloture = dateCloture;
    }

    public StatutReclamation getStatut() {
        return statut;
    }

    public void setStatut(StatutReclamation statut) {
        this.statut = statut;
    }

    public PrioriteReclamation getPriorite() {
        return priorite;
    }

    public void setPriorite(PrioriteReclamation priorite) {
        this.priorite = priorite;
    }

    public TypeReclamation getType() {
        return type;
    }

    public void setType(TypeReclamation type) {
        this.type = type;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getClientId() {
        return clientId;
    }

    public void setClientId(int clientId) {
        this.clientId = clientId;
    }

    // Méthodes métier
    public void traiter() {
        this.statut = StatutReclamation.EN_COURS;
        System.out.println("Réclamation #" + id + " mise en cours de traitement.");
    }

    public void resoudre() {
        this.statut = StatutReclamation.RESOLUE;
        this.dateCloture = LocalDateTime.now();
        System.out.println("Réclamation #" + id + " résolue le " + dateCloture);
    }

    public void fermer() {
        this.statut = StatutReclamation.FERMEE;
        this.dateCloture = LocalDateTime.now();
        System.out.println("Réclamation #" + id + " fermée le " + dateCloture);
    }

    public void rejeter() {
        this.statut = StatutReclamation.REJETEE;
        this.dateCloture = LocalDateTime.now();
        System.out.println("Réclamation #" + id + " rejetée le " + dateCloture);
    }

    public void escalader() {
        switch (this.priorite) {
            case BASSE:
                this.priorite = PrioriteReclamation.NORMALE;
                break;
            case NORMALE:
                this.priorite = PrioriteReclamation.HAUTE;
                break;
            case HAUTE:
                this.priorite = PrioriteReclamation.URGENTE;
                break;
            case URGENTE:
                this.priorite = PrioriteReclamation.CRITIQUE;
                break;
            case CRITIQUE:
                System.out.println("Réclamation déjà au niveau critique maximum.");
                return;
        }
        System.out.println("Réclamation #" + id + " escaladée au niveau " + priorite);
    }

    public boolean isOuverte() {
        return statut == StatutReclamation.OUVERTE || statut == StatutReclamation.EN_COURS;
    }

    public boolean isFermee() {
        return statut == StatutReclamation.FERMEE || 
               statut == StatutReclamation.RESOLUE || 
               statut == StatutReclamation.REJETEE;
    }

    @Override
    public String toString() {
        return "Reclamation{" +
                "id=" + id +
                ", dateCreation=" + dateCreation +
                ", dateCloture=" + dateCloture +
                ", statut=" + statut +
                ", priorite=" + priorite +
                ", type=" + type +
                ", description='" + description + '\'' +
                ", clientId=" + clientId +
                '}';
    }
}