package org.example.service;

import org.example.model.*;

import java.util.List;
import java.util.Objects;

public class VehiculeService {

    private FlotteService flotteService;

    public VehiculeService(FlotteService flotteService) {
        this.flotteService = Objects.requireNonNull(flotteService);
    }

    private void verifierFlotte(Flotte flotte) {

        if (flotte == null ||
                flotteService.rechercherFlotte(flotte.getId()) != flotte) {

            throw new IllegalArgumentException("Flotte inconnue.");
        }
    }

    public void ajouterVehicule(Flotte flotte, Vehicule vehicule) {
        verifierFlotte(flotte);
        flotte.ajouterVehicule(vehicule);
    }

    public Vehicule rechercherVehicule(Flotte flotte, String id) {
        verifierFlotte(flotte);
        return flotte.rechercherVehicule(id);
    }

    public boolean modifierVehicule(Flotte flotte, Vehicule vehicule) {

        verifierFlotte(flotte);

        if (vehicule == null) {
            return false;
        }

        Vehicule ancien = flotte.rechercherVehicule(vehicule.getId());

        if (ancien == null ||
                ancien.getType() != vehicule.getType() ||
                ancien.getClass() != vehicule.getClass()) {

            return false;
        }

        if (ancien instanceof VehiculeElectrique a &&
                vehicule instanceof VehiculeElectrique v) {

            a.setNiveauBatterie(v.getNiveauBatterie());
        }

        ancien.setEtat(vehicule.getEtat());

        return true;
    }

    public boolean supprimerVehicule(Flotte flotte, String id) {
        verifierFlotte(flotte);
        return flotte.supprimerVehicule(id);
    }

    public boolean deplacerVehicule(Vehicule vehicule,
                                    Station destination) {

        if (vehicule == null || destination == null ||
                vehicule.getEtat() == EtatVehicule.EN_LOCATION) {
            return false;
        }

        for (Flotte flotte : flotteService.getFlottes()) {

            if (flotte.getVehicules().contains(vehicule) &&
                    flotte.getStations().contains(destination)) {

                if (vehicule.getStationActuelle() == destination) {
                    return true;
                }

                return destination.ajouterVehicule(vehicule);
            }
        }

        return false;
    }

    public void mettreEnMaintenance(Vehicule vehicule) {

        if (vehicule.getEtat() == EtatVehicule.EN_LOCATION ||
                vehicule.getEtat() == EtatVehicule.HORS_SERVICE) {

            throw new IllegalStateException(
                    "Maintenance impossible dans cet état.");
        }

        vehicule.setEtat(EtatVehicule.EN_MAINTENANCE);
    }

    public void terminerMaintenance(Vehicule vehicule) {

        if (vehicule.getEtat() != EtatVehicule.EN_MAINTENANCE) {
            throw new IllegalStateException(
                    "Ce véhicule n'est pas en maintenance.");
        }

        for (Panne panne : vehicule.getHistoriquePannes()) {
            if (!panne.estResolue()) {
                throw new IllegalStateException(
                        "Une panne reste non résolue.");
            }
        }

        vehicule.setEtat(EtatVehicule.DISPONIBLE);
    }

    public List<Vehicule> getVehiculesDisponibles(Flotte flotte) {

        verifierFlotte(flotte);

        return flotte.getVehicules()
                .stream()
                .filter(Vehicule::estDisponible)
                .toList();
    }

    public List<VehiculeElectrique> getVehiculesBatterieFaible(
            Flotte flotte) {

        verifierFlotte(flotte);

        return flotte.getVehicules()
                .stream()
                .filter(v -> v instanceof VehiculeElectrique)
                .map(v -> (VehiculeElectrique) v)
                .filter(VehiculeElectrique::batterieFaible)
                .toList();
    }

    public List<Vehicule> getVehiculesEnMaintenance(Flotte flotte) {

        verifierFlotte(flotte);

        return flotte.getVehicules()
                .stream()
                .filter(v -> v.getEtat() ==
                        EtatVehicule.EN_MAINTENANCE)
                .toList();
    }
}