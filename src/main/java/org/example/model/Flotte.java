package org.example.model;

import java.util.ArrayList;
import java.util.List;

public class Flotte {

    private String id;
    private String nom;
    private String ville;

    private List<Station> stations;
    private List<Vehicule> vehicules;
    private List<Trajet> trajets;

    // Constructeur
    public Flotte(String id, String nom, String ville) {

        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Identifiant invalide.");
        }

        this.id = id;
        this.nom = nom;
        this.ville = ville;

        this.stations = new ArrayList<>();
        this.vehicules = new ArrayList<>();
        this.trajets = new ArrayList<>();
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getVille() {
        return ville;
    }

    public List<Station> getStations() {
        return List.copyOf(stations);
    }

    public List<Vehicule> getVehicules() {
        return List.copyOf(vehicules);
    }

    public List<Trajet> getTrajets() {
        return List.copyOf(trajets);
    }

    // Setters
    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setVille(String ville) {
        this.ville = ville;
    }

    // Gestion des stations
    public void ajouterStation(Station station) {

        if (station == null || station.getId() == null ||
                station.getId().isBlank() ||
                rechercherStation(station.getId()) != null) {

            throw new IllegalArgumentException("Station invalide ou existante.");
        }

        for (Vehicule v : station.getVehicules()) {
            if (!vehicules.contains(v)) {
                throw new IllegalArgumentException(
                        "Véhicule étranger à la flotte.");
            }
        }

        stations.add(station);
    }

    public Station rechercherStation(String id) {

        for (Station station : stations) {
            if (station.getId().equals(id)) {
                return station;
            }
        }

        return null;
    }

    public boolean supprimerStation(String id) {
        Station station = rechercherStation(id);

        if (station == null || !station.estVide()) {
            return false;
        }

        for (Trajet trajet : trajets) {
            if (trajet.getStationDepart() == station ||
                    trajet.getStationArrivee() == station) {
                return false;
            }
        }

        return stations.remove(station);
    }

    // Gestion des véhicules
    public void ajouterVehicule(Vehicule vehicule) {

        if (vehicule == null || vehicule.getId().isBlank() ||
                rechercherVehicule(vehicule.getId()) != null) {

            throw new IllegalArgumentException(
                    "Véhicule invalide ou existant.");
        }

        if (vehicule.getStationActuelle() != null &&
                !stations.contains(vehicule.getStationActuelle())) {

            throw new IllegalArgumentException(
                    "Station étrangère à la flotte.");
        }

        vehicules.add(vehicule);
    }

    public Vehicule rechercherVehicule(String id) {

        for (Vehicule vehicule : vehicules) {
            if (vehicule.getId().equals(id)) {
                return vehicule;
            }
        }

        return null;
    }

    public boolean supprimerVehicule(String id) {
        Vehicule vehicule = rechercherVehicule(id);

        if (vehicule == null ||
                vehicule.getEtat() == EtatVehicule.EN_LOCATION) {
            return false;
        }

        for (Trajet trajet : trajets) {
            if (trajet.getVehicule() == vehicule) {
                return false;
            }
        }

        vehicule.setStationActuelle(null);

        return vehicules.remove(vehicule);
    }

    // Gestion des trajets
    public void ajouterTrajet(Trajet trajet) {

        if (trajet == null ||
                !vehicules.contains(trajet.getVehicule()) ||
                !stations.contains(trajet.getStationDepart()) ||
                !stations.contains(trajet.getStationArrivee())) {

            throw new IllegalArgumentException("Trajet invalide.");
        }

        for (Trajet t : trajets) {
            if (t.getId().equals(trajet.getId())) {
                throw new IllegalArgumentException("Trajet déjà existant.");
            }
        }

        trajets.add(trajet);
    }
}