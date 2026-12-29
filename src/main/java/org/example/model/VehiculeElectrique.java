package org.example.model;

public class VehiculeElectrique extends Vehicule {

    private double niveauBatterie;
    private double consommationParKm;

    // Constructeur
    public VehiculeElectrique(String id, TypeVehicule type,
                              double niveauBatterie,
                              double consommationParKm) {

        super(id, type);

        if (type != TypeVehicule.VELO_ELECTRIQUE &&
                type != TypeVehicule.TROTTINETTE_ELECTRIQUE &&
                type != TypeVehicule.SCOOTER_ELECTRIQUE &&
                type != TypeVehicule.AUTRE) {

            throw new IllegalArgumentException(
                    "Type de véhicule électrique invalide.");
        }

        setNiveauBatterie(niveauBatterie);

        if (!Double.isFinite(consommationParKm) ||
                consommationParKm <= 0) {

            throw new IllegalArgumentException(
                    "Consommation invalide.");
        }

        this.consommationParKm = consommationParKm;
    }

    // Getter
    public double getNiveauBatterie() {
        return niveauBatterie;
    }

    // Setter
    public void setNiveauBatterie(double niveau) {

        if (!Double.isFinite(niveau) ||
                niveau < 0 || niveau > 100) {

            throw new IllegalArgumentException(
                    "Niveau de batterie invalide.");
        }

        this.niveauBatterie = niveau;
    }

    // Recharger complètement la batterie
    public void recharger() {
        niveauBatterie = 100;
    }

    // Vérifier si la batterie est faible
    public boolean batterieFaible() {
        return niveauBatterie <= 20;
    }

    public double getConsommationParKm() {
        return consommationParKm;
    }

    // Diminuer le niveau de batterie
    public void diminuerBatterie(double distance) {

        if (!Double.isFinite(distance) || distance < 0) {
            throw new IllegalArgumentException(
                    "Distance invalide.");
        }

        double consommation = distance * consommationParKm;

        if (consommation > niveauBatterie) {
            throw new IllegalStateException(
                    "Batterie insuffisante.");
        }

        niveauBatterie -= consommation;
    }

    // Effectuer un trajet
    @Override
    public void effectuerTrajet(double distance) {

        if (getEtat() == EtatVehicule.EN_MAINTENANCE ||
                getEtat() == EtatVehicule.HORS_SERVICE) {

            throw new IllegalStateException(
                    "Ce véhicule ne peut pas effectuer de trajet.");
        }

        diminuerBatterie(distance);
        ajouterKilometrage(distance);
    }
}