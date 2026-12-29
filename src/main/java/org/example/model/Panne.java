package org.example.model;

import java.time.LocalDateTime;
import java.math.BigDecimal;

public class Panne {

    private String id;
    private String description;
    private LocalDateTime dateSignalement;
    private LocalDateTime dateResolution;
    private boolean resolue;
    private BigDecimal coutReparation;

    // Constructeur
    public Panne(String id, String description,
                 LocalDateTime dateSignalement) {
        this.id = id;
        this.description = description;
        this.dateSignalement = dateSignalement;
        this.dateResolution = null;
        this.resolue = false;
        this.coutReparation = BigDecimal.ZERO;
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public LocalDateTime getDateSignalement() {
        return dateSignalement;
    }

    public LocalDateTime getDateResolution() {
        return dateResolution;
    }

    public boolean estResolue() {
        return resolue;
    }

    public BigDecimal getCoutReparation() {
        return coutReparation;
    }

    // Résolution de la panne
    public void resoudre(LocalDateTime date, BigDecimal cout) {
        if (resolue) {
            throw new IllegalStateException("Panne déjà résolue.");
        }

        if (date == null || date.isBefore(dateSignalement)) {
            throw new IllegalArgumentException("Date invalide.");
        }

        if (cout == null || cout.signum() < 0) {
            throw new IllegalArgumentException("Coût invalide.");
        }

        this.dateResolution = date;
        this.coutReparation = cout;
        this.resolue = true;
    }
}