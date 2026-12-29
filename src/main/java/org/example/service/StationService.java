package org.example.service;

import org.example.model.Flotte;
import org.example.model.Station;

import java.util.List;
import java.util.Objects;

public class StationService {

    private FlotteService flotteService;

    // Constructeur
    public StationService(FlotteService flotteService) {
        this.flotteService = Objects.requireNonNull(flotteService);
    }

    private void verifierFlotte(Flotte flotte) {
        if (flotte == null ||
                flotteService.rechercherFlotte(flotte.getId()) != flotte) {
            throw new IllegalArgumentException("Flotte inconnue.");
        }
    }

    public void ajouterStation(Flotte flotte, Station station) {
        verifierFlotte(flotte);
        flotte.ajouterStation(station);
    }

    public Station rechercherStation(Flotte flotte, String id) {
        verifierFlotte(flotte);
        return flotte.rechercherStation(id);
    }

    public boolean modifierStation(Flotte flotte, Station station) {
        verifierFlotte(flotte);

        if (station == null) {
            return false;
        }

        Station ancienne = flotte.rechercherStation(station.getId());

        if (ancienne == null ||
                station.getCapacite() < ancienne.getNombreVehicules()) {
            return false;
        }

        ancienne.setCapacite(station.getCapacite());
        ancienne.setNom(station.getNom());
        ancienne.setAdresse(station.getAdresse());
        ancienne.setZone(station.getZone());

        ancienne.setCoordonnees(
                station.getLatitude(),
                station.getLongitude());

        return true;
    }

    public boolean supprimerStation(Flotte flotte, String id) {
        verifierFlotte(flotte);
        return flotte.supprimerStation(id);
    }

    public Station clonerStation(Station station, String nouvelId) {

        return new Station(
                nouvelId,
                station.getNom() + " (copie)",
                station.getAdresse(),
                station.getZone(),
                station.getLatitude(),
                station.getLongitude(),
                station.getCapacite());
    }

    public List<Station> getStationsPleines(Flotte flotte) {
        verifierFlotte(flotte);

        return flotte.getStations()
                .stream()
                .filter(Station::estPleine)
                .toList();
    }

    public List<Station> getStationsVides(Flotte flotte) {
        verifierFlotte(flotte);

        return flotte.getStations()
                .stream()
                .filter(Station::estVide)
                .toList();
    }
}