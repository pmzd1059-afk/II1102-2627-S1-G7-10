package org.example.model;

public class VehiculeClassique extends Vehicule {

    // Constructeurs
    public VehiculeClassique(String id) {
        this(id, TypeVehicule.VELO_CLASSIQUE);
    }

    public VehiculeClassique(String id, TypeVehicule type) {
        super(id, type);

        if (type != TypeVehicule.VELO_CLASSIQUE &&
                type != TypeVehicule.AUTRE) {
            throw new IllegalArgumentException(
                    "Type de véhicule classique invalide.");
        }
    }

    @Override
    public void effectuerTrajet(double distance) {

        if (getEtat() == EtatVehicule.EN_MAINTENANCE ||
                getEtat() == EtatVehicule.HORS_SERVICE) {

            throw new IllegalStateException(
                    "Ce véhicule ne peut pas effectuer de trajet.");
        }

        ajouterKilometrage(distance);
    }
}