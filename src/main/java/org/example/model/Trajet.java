package org.example.model;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Objects;

public class Trajet {

    private String id;
    private Vehicule vehicule;
    private Station stationDepart;
    private Station stationArrivee;
    private LocalDateTime dateHeureDepart;
    private LocalDateTime dateHeureArrivee;
    private double distance;
    private BigDecimal prixPaye;

    // Constructeur
    public Trajet(String id, Vehicule vehicule,
                  Station stationDepart, Station stationArrivee,
                  LocalDateTime dateHeureDepart,
                  LocalDateTime dateHeureArrivee,
                  double distance, BigDecimal prixPaye) {

        this.id = Objects.requireNonNull(id);
        this.vehicule = Objects.requireNonNull(vehicule);
        this.stationDepart = Objects.requireNonNull(stationDepart);
        this.stationArrivee = Objects.requireNonNull(stationArrivee);
        this.dateHeureDepart = Objects.requireNonNull(dateHeureDepart);
        this.dateHeureArrivee = Objects.requireNonNull(dateHeureArrivee);

        if (!dateHeureArrivee.isAfter(dateHeureDepart)) {
            throw new IllegalArgumentException("Dates invalides.");
        }

        if (!Double.isFinite(distance) || distance <= 0) {
            throw new IllegalArgumentException("Distance invalide.");
        }

        if (prixPaye == null || prixPaye.signum() < 0) {
            throw new IllegalArgumentException("Prix invalide.");
        }

        this.distance = distance;
        this.prixPaye = prixPaye;
    }

    // Getters
    public String getId() {
        return id;
    }

    public Vehicule getVehicule() {
        return vehicule;
    }

    public Station getStationDepart() {
        return stationDepart;
    }

    public Station getStationArrivee() {
        return stationArrivee;
    }

    public LocalDateTime getDateHeureDepart() {
        return dateHeureDepart;
    }

    public LocalDateTime getDateHeureArrivee() {
        return dateHeureArrivee;
    }

    public double getDistance() {
        return distance;
    }

    public BigDecimal getPrixPaye() {
        return prixPaye;
    }

    public Duration calculerDuree() {
        return Duration.between(dateHeureDepart, dateHeureArrivee);
    }

    public double calculerVitesseMoyenne() {
        Duration duree = calculerDuree();

        double heures = (duree.getSeconds()
                + duree.getNano() / 1_000_000_000.0) / 3600.0;

        return distance / heures;
    }
}