package org.example.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class GestionVehiculesTest {

    @Test
    void testerTrajetVehiculeClassique() {
        VehiculeClassique vehicule = new VehiculeClassique("V001");

        vehicule.effectuerTrajet(10);

        assertEquals(10.0, vehicule.getKilometrage(), 0.001);
    }

    @Test
    void testerConsommationBatterie() {
        VehiculeElectrique vehicule = new VehiculeElectrique(
                "V002", TypeVehicule.VELO_ELECTRIQUE, 100, 2);

        vehicule.effectuerTrajet(10);

        assertEquals(80.0, vehicule.getNiveauBatterie(), 0.001);
        assertEquals(10.0, vehicule.getKilometrage(), 0.001);
    }

    @Test
    void testerVehiculeEnMaintenance() {
        VehiculeClassique vehicule = new VehiculeClassique("V003");

        vehicule.setEtat(EtatVehicule.EN_MAINTENANCE);

        assertThrows(IllegalStateException.class,
                () -> vehicule.effectuerTrajet(5));
    }

    @Test
    void testerStationPleine() {
        Station station = new Station(
                "S001", "Station Paris", "Paris",
                "Centre", 48.8566, 2.3522, 1);

        VehiculeClassique v1 = new VehiculeClassique("V001");
        VehiculeClassique v2 = new VehiculeClassique("V002");

        assertTrue(station.ajouterVehicule(v1));
        assertFalse(station.ajouterVehicule(v2));
        assertTrue(station.estPleine());
    }

    @Test
    void testerDeplacementVehicule() {
        Station s1 = new Station(
                "S001", "Station A", "Paris",
                "Centre", 48.85, 2.35, 5);

        Station s2 = new Station(
                "S002", "Station B", "Paris",
                "Nord", 48.89, 2.35, 5);

        VehiculeClassique vehicule = new VehiculeClassique("V001");

        s1.ajouterVehicule(vehicule);
        s2.ajouterVehicule(vehicule);

        assertTrue(s1.estVide());
        assertEquals(1, s2.getNombreVehicules());
        assertEquals(s2, vehicule.getStationActuelle());
    }

    @Test
    void testerBatterieInsuffisante() {
        VehiculeElectrique vehicule = new VehiculeElectrique(
                "V004", TypeVehicule.VELO_ELECTRIQUE, 10, 2);

        assertThrows(IllegalStateException.class,
                () -> vehicule.effectuerTrajet(20));

        assertEquals(10.0, vehicule.getNiveauBatterie(), 0.001);
        assertEquals(0.0, vehicule.getKilometrage(), 0.001);
    }
}