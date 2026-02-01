package org.example.entities;

public abstract class Preferences {
    protected int id;
    protected int clientId; // Foreign key to Client

    // Constructeur vide
    public Preferences() {
    }

    // Constructeur avec ID
    public Preferences(int id) {
        this.id = id;
    }

    // Constructeur avec ID et clientId
    public Preferences(int id, int clientId) {
        this.id = id;
        this.clientId = clientId;
    }

    // Getter et Setter
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getClientId() {
        return clientId;
    }

    public void setClientId(int clientId) {
        this.clientId = clientId;
    }

    // Méthode abstraite que chaque axe doit implémenter
    public abstract String getType();

    @Override
    public String toString() {
        return "Preferences{" +
                "id=" + id +
                ", clientId=" + clientId +
                ", type='" + getType() + '\'' +
                '}';
    }
}