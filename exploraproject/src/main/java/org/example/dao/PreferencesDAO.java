package org.example.dto;

public abstract class PreferencesDTO {
    protected int id;

    // Constructeur vide
    public PreferencesDTO() {
    }

    // Constructeur avec ID
    public PreferencesDTO(int id) {
        this.id = id;
    }

    // Getter et Setter
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    // Méthode abstraite que chaque axe doit implémenter
    public abstract String getType();

    @Override
    public String toString() {
        return "PreferencesDTO{" +
                "id=" + id +
                ", type='" + getType() + '\'' +
                '}';
    }
}