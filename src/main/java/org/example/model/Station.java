package org.example.model;

import java.util.ArrayList;
import java.util.List;

public class Station {

    private String id;
    private String nom;
    private String adresse;
    private String zone;
    private double latitude;
    private double longitude;
    private int capacite;
    private List<Vehicule> vehicules;

    // Constructeur
    public Station(String id, String nom, String adresse,
                   String zone, double latitude,
                   double longitude, int capacite) {

        this.id = id;
        this.nom = nom;
        this.adresse = adresse;
        this.zone = zone;
        this.vehicules = new ArrayList<>();

        setCoordonnees(latitude, longitude);
        setCapacite(capacite);
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getAdresse() {
        return adresse;
    }

    public String getZone() {
        return zone;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public int getCapacite() {
        return capacite;
    }

    public List<Vehicule> getVehicules() {
        return List.copyOf(vehicules);
    }

    // Setters
    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public void setZone(String zone) {
        this.zone = zone;
    }

    public void setCoordonnees(double latitude,
                               double longitude) {

        if (!Double.isFinite(latitude) ||
                !Double.isFinite(longitude) ||
                latitude < -90 || latitude > 90 ||
                longitude < -180 || longitude > 180) {

            throw new IllegalArgumentException(
                    "Coordonnées GPS invalides.");
        }

        this.latitude = latitude;
        this.longitude = longitude;
    }

    public void setCapacite(int capacite) {
        if (capacite <= 0 || capacite < vehicules.size()) {
            throw new IllegalArgumentException(
                    "Capacité invalide.");
        }

        this.capacite = capacite;
    }

    // Ajouter un véhicule
    public boolean ajouterVehicule(Vehicule vehicule) {

        if (vehicule == null || estPleine()) {
            return false;
        }

        for (Vehicule v : vehicules) {
            if (v.getId().equals(vehicule.getId())) {
                return false;
            }
        }

        Station ancienneStation = vehicule.getStationActuelle();

        if (ancienneStation != null) {
            ancienneStation.retirerVehicule(vehicule.getId());
        }

        vehicules.add(vehicule);
        vehicule.affecterStation(this);

        return true;
    }

    // Retirer un véhicule
    public boolean retirerVehicule(String id) {

        for (int i = 0; i < vehicules.size(); i++) {

            Vehicule vehicule = vehicules.get(i);

            if (vehicule.getId().equals(id)) {
                vehicules.remove(i);
                vehicule.affecterStation(null);
                return true;
            }
        }

        return false;
    }

    // Nombre de véhicules présents
    public int getNombreVehicules() {
        return vehicules.size();
    }

    // Nombre de places disponibles
    public int getPlacesDisponibles() {
        return capacite - vehicules.size();
    }

    // Taux d'occupation
    public double getTauxOccupation() {
        return (double) vehicules.size() / capacite;
    }

    // Vérifier si la station est pleine
    public boolean estPleine() {
        return vehicules.size() >= capacite;
    }

    // Vérifier si la station est vide
    public boolean estVide() {
        return vehicules.isEmpty();
    }
}