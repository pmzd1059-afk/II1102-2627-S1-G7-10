package org.example.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public abstract class Vehicule {

    private String id;
    private TypeVehicule type;
    private EtatVehicule etat;
    private Station stationActuelle;
    private double kilometrage;
    private List<Panne> historiquePannes;

    // Constructeur
    protected Vehicule(String id, TypeVehicule type) {
        this.id = Objects.requireNonNull(id);
        this.type = Objects.requireNonNull(type);
        this.etat = EtatVehicule.DISPONIBLE;
        this.stationActuelle = null;
        this.kilometrage = 0;
        this.historiquePannes = new ArrayList<>();
    }

    // Getters
    public String getId() {
        return id;
    }

    public TypeVehicule getType() {
        return type;
    }

    public EtatVehicule getEtat() {
        return etat;
    }

    public Station getStationActuelle() {
        return stationActuelle;
    }

    public double getKilometrage() {
        return kilometrage;
    }

    public List<Panne> getHistoriquePannes() {
        return List.copyOf(historiquePannes);
    }

    // Setters
    public void setEtat(EtatVehicule etat) {
        this.etat = Objects.requireNonNull(etat);
    }

    public void setStationActuelle(Station station) {
        if (station == stationActuelle) {
            return;
        }

        if (station == null) {
            if (stationActuelle != null) {
                stationActuelle.retirerVehicule(id);
            }
        } else if (!station.ajouterVehicule(this)) {
            throw new IllegalStateException(
                    "Impossible d'affecter le véhicule à la station.");
        }
    }

    // Mise à jour interne de l'association
    void affecterStation(Station station) {
        this.stationActuelle = station;
    }

    // Méthodes métier
    public void ajouterKilometrage(double distance) {
        if (!Double.isFinite(distance) || distance < 0) {
            throw new IllegalArgumentException("Distance invalide.");
        }

        kilometrage += distance;
    }

    public boolean estDisponible() {
        return etat == EtatVehicule.DISPONIBLE;
    }

    public void signalerPanne(Panne panne) {
        historiquePannes.add(Objects.requireNonNull(panne));

        if (etat != EtatVehicule.HORS_SERVICE) {
            etat = EtatVehicule.EN_MAINTENANCE;
        }
    }

    public int getNombrePannes() {
        return historiquePannes.size();
    }

    // Méthode abstraite
    public abstract void effectuerTrajet(double distance);
}