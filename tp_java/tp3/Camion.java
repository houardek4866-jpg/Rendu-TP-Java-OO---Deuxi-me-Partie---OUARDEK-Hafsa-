import java.util.ArrayList;

public class Camion extends Vehicule {
    private ArrayList<Colis> cargaison;

    public Camion(String modele, String immatriculation, double longueur, double poidsVide) {
        super(modele, immatriculation, longueur, poidsVide);
        this.cargaison = new ArrayList<>();
    }

    public int ajouter(Colis c) {
        cargaison.add(c);
        return cargaison.size();
    }

    public boolean retirer(Colis c) {
        return cargaison.remove(c);
    }

    public double poidsCamion() {
        double poids = getPoids();
        for (Colis c : cargaison) poids += c.getPoids();
        return poids;
    }

    @Override
    public double getPoids() {
        return poidsCamion();
    }

    @Override
    public String toString() {
        return super.toString() + " | Cargaison (" + cargaison.size() + " colis): " + cargaison;
    }
}
