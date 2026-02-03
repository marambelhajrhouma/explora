package com.esprit.transport.model;

public enum StatutBillet {
    EN_ATTENTE,    // Réservé mais pas encore payé
    PAYE,          // Payé mais pas confirmé par admin
    CONFIRME,      // Confirmé par admin
    ANNULE         // Annulé
}