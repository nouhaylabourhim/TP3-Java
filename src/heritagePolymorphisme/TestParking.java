package heritagePolymorphisme;

public class TestParking {
    public static void main(String[] args) {

        // a
        Vehicule[] v = new Vehicule[4];

        // b
        v[0] = new Voiture("AA11", "Toyota", 4);
        v[1] = new Voiture("BB22", "Honda", 5);
        v[2] = new Moto("CC33", "Yamaha", true);
        v[3] = new Camion("DD44", "Volvo", 10.5);

        // c
        for (Vehicule veh : v) {
            veh.stationner();
            veh.afficher();
            System.out.println("------------------");
        }

        // d
        System.out.println("=== Les voitures seulement ===");
        for (Vehicule veh : v) {
            if (veh instanceof Voiture) {
                veh.afficher();
            }
        }

        // e
        Vehicule x = new Moto("11C22", "Yamaha", true);
        if (x instanceof Voiture) {
            Voiture v1 = (Voiture) x;
            System.out.println("Downcasting réussi !");
        } else {
            System.out.println("Erreur : x n'est pas une Voiture !");
        }
    }
}