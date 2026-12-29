package org.example.service;

import org.example.model.*;

import java.util.ArrayList;
import java.util.List;

public class FlotteService {

    private List<Flotte> flottes = new ArrayList<>();

    // Créer une flotte
    public void ajouterFlotte(Flotte flotte) {

        if (flotte == null ||
                rechercherFlotte(flotte.getId()) != null) {

            throw new IllegalArgumentException(
                    "Flotte invalide ou existante.");
        }

        flottes.add(flotte);
    }

    // Rechercher une flotte
    public Flotte rechercherFlotte(String id) {

        for (Flotte flotte : flottes) {
            if (flotte.getId().equals(id)) {
                return flotte;
            }
        }

        return null;
    }

    // Modifier une flotte
    public boolean modifierFlotte(String id, String nom, String ville) {
        Flotte flotte = rechercherFlotte(id);

        if (flotte == null) {
            return false;
        }

        flotte.setNom(nom);
        flotte.setVille(ville);

        return true;
    }

    // Supprimer une flotte
    public boolean supprimerFlotte(String id) {
        Flotte flotte = rechercherFlotte(id);

        return flotte != null && flottes.remove(flotte);
    }

    public List<Flotte> getFlottes() {
        return List.copyOf(flottes);
    }

    // Cloner une flotte
    public Flotte clonerFlotte(String id, String nouvelId) {

        Flotte originale = rechercherFlotte(id);

        if (originale == null) {
            throw new IllegalArgumentException("Flotte introuvable.");
        }

        if (rechercherFlotte(nouvelId) != null) {
            throw new IllegalArgumentException("Identifiant déjà utilisé.");
        }

        Flotte copie = new Flotte(
                nouvelId,
                originale.getNom() + " (copie)",
                originale.getVille());

        // Cloner les stations
        for (Station s : originale.getStations()) {

            Station nouvelleStation = new Station(
                    nouvelId + "-" + s.getId(),
                    s.getNom(),
                    s.getAdresse(),
                    s.getZone(),
                    s.getLatitude(),
                    s.getLongitude(),
                    s.getCapacite());

            copie.ajouterStation(nouvelleStation);
        }

        // Cloner les véhicules
        for (Vehicule v : originale.getVehicules()) {

            Vehicule nouveauVehicule;

            if (v instanceof VehiculeElectrique electrique) {

                nouveauVehicule = new VehiculeElectrique(
                        nouvelId + "-" + v.getId(),
                        v.getType(),
                        100,
                        electrique.getConsommationParKm());

            } else {

                nouveauVehicule = new VehiculeClassique(
                        nouvelId + "-" + v.getId(),
                        v.getType());
            }

            copie.ajouterVehicule(nouveauVehicule);

            if (v.getStationActuelle() != null) {

                Station destination = copie.rechercherStation(
                        nouvelId + "-" + v.getStationActuelle().getId());

                nouveauVehicule.setStationActuelle(destination);
            }
        }

        ajouterFlotte(copie);

        return copie;
    }
}