package org.example.service;

import org.example.model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class GestionServicesTest {

    private FlotteService flotteService;
    private StationService stationService;
    private VehiculeService vehiculeService;

    private Flotte flotte;
    private Station station1;
    private Station station2;

    @BeforeEach
    void initialiser() {

        flotteService = new FlotteService();
        stationService = new StationService(flotteService);
        vehiculeService = new VehiculeService(flotteService);

        flotte = new Flotte("F001", "Flotte Paris", "Paris");

        station1 = new Station(
                "S001", "Station A", "Paris",
                "Centre", 48.85, 2.35, 2);

        station2 = new Station(
                "S002", "Station B", "Paris",
                "Nord", 48.89, 2.35, 1);

        flotteService.ajouterFlotte(flotte);

        stationService.ajouterStation(flotte, station1);
        stationService.ajouterStation(flotte, station2);
    }

    // Test 1 : Gestion des flottes
    @Test
    void testerGestionFlotte() {

        assertEquals(flotte,
                flotteService.rechercherFlotte("F001"));

        assertTrue(flotteService.modifierFlotte(
                "F001", "Nouvelle flotte", "Paris"));

        assertEquals("Nouvelle flotte", flotte.getNom());

        assertTrue(flotteService.supprimerFlotte("F001"));
        assertTrue(flotteService.getFlottes().isEmpty());
    }

    // Test 2 : Modification d'une station
    @Test
    void testerModificationStation() {

        Station nouvelle = new Station(
                "S001", "Station modifiée", "Paris",
                "Sud", 48.85, 2.35, 10);

        assertTrue(stationService.modifierStation(flotte, nouvelle));

        assertEquals("Station modifiée", station1.getNom());
        assertEquals(10, station1.getCapacite());
    }

    // Test 3 : Gestion des véhicules
    @Test
    void testerGestionVehicule() {

        VehiculeClassique vehicule = new VehiculeClassique("V001");

        vehiculeService.ajouterVehicule(flotte, vehicule);

        assertEquals(vehicule,
                vehiculeService.rechercherVehicule(flotte, "V001"));

        assertTrue(vehiculeService.supprimerVehicule(flotte, "V001"));

        assertTrue(flotte.getVehicules().isEmpty());
    }

    // Test 4 : Déplacement vers une station pleine
    @Test
    void testerDeplacementStationPleine() {

        VehiculeClassique v1 = new VehiculeClassique("V001");
        VehiculeClassique v2 = new VehiculeClassique("V002");

        vehiculeService.ajouterVehicule(flotte, v1);
        vehiculeService.ajouterVehicule(flotte, v2);

        station1.ajouterVehicule(v1);
        station2.ajouterVehicule(v2);

        assertFalse(vehiculeService.deplacerVehicule(v1, station2));

        assertEquals(station1, v1.getStationActuelle());

        assertTrue(stationService.getStationsPleines(flotte)
                .contains(station2));
    }

    // Test 5 : Clonage d'une flotte
    @Test
    void testerClonageFlotte() {

        VehiculeElectrique vehicule = new VehiculeElectrique(
                "V001", TypeVehicule.VELO_ELECTRIQUE, 50, 2);

        vehiculeService.ajouterVehicule(flotte, vehicule);
        station1.ajouterVehicule(vehicule);

        Flotte copie = flotteService.clonerFlotte("F001", "F002");

        assertEquals(2, copie.getStations().size());
        assertEquals(1, copie.getVehicules().size());

        assertNotSame(flotte, copie);
        assertNotSame(vehicule, copie.getVehicules().get(0));

        copie.getStations().get(0).setNom("Station copiée");

        assertEquals("Station A", station1.getNom());
    }

    // Test 6 : Clonage d'une station
    @Test
    void testerClonageStation() {

        Station copie = stationService.clonerStation(
                station1, "S003");

        assertEquals("S003", copie.getId());
        assertEquals(station1.getCapacite(), copie.getCapacite());
        assertNotSame(station1, copie);
        assertTrue(copie.estVide());
    }

    // Test 7 : Gestion de la maintenance
    @Test
    void testerMaintenance() {

        VehiculeClassique vehicule = new VehiculeClassique("V001");

        LocalDateTime date = LocalDateTime.now();

        Panne panne = new Panne("P001", "Frein défectueux", date);

        vehicule.signalerPanne(panne);

        assertEquals(EtatVehicule.EN_MAINTENANCE,
                vehicule.getEtat());

        assertThrows(IllegalStateException.class,
                () -> vehiculeService.terminerMaintenance(vehicule));

        panne.resoudre(date.plusHours(2), new BigDecimal("25.00"));

        vehiculeService.terminerMaintenance(vehicule);

        assertEquals(EtatVehicule.DISPONIBLE,
                vehicule.getEtat());
    }

    // Test 8 : Détection d'une batterie faible
    @Test
    void testerBatterieFaible() {

        VehiculeElectrique vehicule = new VehiculeElectrique(
                "V001", TypeVehicule.VELO_ELECTRIQUE, 15, 2);

        vehiculeService.ajouterVehicule(flotte, vehicule);

        assertTrue(vehiculeService
                .getVehiculesBatterieFaible(flotte)
                .contains(vehicule));
    }
}