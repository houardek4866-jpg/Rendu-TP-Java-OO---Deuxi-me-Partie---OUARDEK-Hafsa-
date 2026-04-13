import java.util.ArrayList;

public class Voiture extends Vehicule {
    private int capaciteMax;
    private ArrayList<Voyageur> passagers;

    public Voiture(String modele, String immatriculation, double longueur, double poidsVide, int capaciteMax) {
        super(modele, immatriculation, longueur, poidsVide);
        this.capaciteMax = capaciteMax;
        this.passagers = new ArrayList<>();
    }

    public int monter(Voyageur p) throws Exception {
        if (passagers.size() >= capaciteMax) throw new Exception("Voiture pleine !");
        passagers.add(p);
        return passagers.size();
    }

    public boolean descendre(Voyageur p) {
        return passagers.remove(p);
    }

    public double poidsVoiture() {
        double poids = super.getPoids();
        poids += passagers.size() * 70.0;
        return poids;
    }

    @Override
    public double getPoids() {
        return poidsVoiture();
    }

    public ArrayList<Voyageur> getPassagers() { return passagers; }

    @Override
    public String toString() {
        return super.toString() + " | Passagers: " + passagers.size() + "/" + capaciteMax;
    }
}
