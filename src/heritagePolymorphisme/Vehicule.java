package heritagePolymorphisme;

public class Vehicule {
    protected String matricule;
    protected String marque;

    // le constructeur parametre
    public Vehicule(String matricule, String marque) {
        this.matricule = matricule;
        this.marque = marque;
    }

    // la methode stationner()
    public void stationner() {
        System.out.println("Le vehicule se gare dans le parking.");
    }

    // la methode afficher()
    public void afficher() {
        System.out.println("Matricule : " + matricule + ", Marque : " + marque);
    }

}
