import java.util.Stack;

public class CarFerry extends Vehicule {
    private double longueurCale;
    private double chargeMaxCale;
    private Stack<Vehicule> pileGauche;
    private Stack<Vehicule> pileDroite;

    public CarFerry(String modele, String immatriculation, double longueur, double poidsVide,
                    double longueurCale, double chargeMaxCale) {
        super(modele, immatriculation, longueur, poidsVide);
        this.longueurCale = longueurCale;
        this.chargeMaxCale = chargeMaxCale;
        this.pileGauche = new Stack<>();
        this.pileDroite = new Stack<>();
    }

    private double longueurOccupee() {
        double total = 0;
        for (Vehicule v : pileGauche) total += v.getLongueur();
        for (Vehicule v : pileDroite) total += v.getLongueur();
        return total;
    }

    private double poidsGauche() {
        double poids = 0;
        for (Vehicule v : pileGauche) poids += v.getPoids();
        return poids;
    }

    private double poidsDroite() {
        double poids = 0;
        for (Vehicule v : pileDroite) poids += v.getPoids();
        return poids;
    }

    public void embarquer(Vehicule v) throws Exception {
        if (longueurOccupee() + v.getLongueur() > longueurCale)
            throw new Exception("Cale pleine en longueur !");
        if (poidsCarFerry() + v.getPoids() > chargeMaxCale)
            throw new Exception("Charge maximale dépassée !");
        if (poidsGauche() <= poidsDroite())
            pileGauche.push(v);
        else
            pileDroite.push(v);
    }

    public void debarquer(Vehicule v) throws Exception {
        if (!pileGauche.isEmpty() && pileGauche.peek() == v) { pileGauche.pop(); return; }
        if (!pileDroite.isEmpty() && pileDroite.peek() == v) { pileDroite.pop(); return; }
        throw new Exception("Véhicule inaccessible ou non trouvé !");
    }

    public double poidsCarFerry() {
        double poids = super.getPoids();
        for (Vehicule v : pileGauche) poids += v.getPoids();
        for (Vehicule v : pileDroite) poids += v.getPoids();
        return poids;
    }

    public double propVoiture() {
        int total = pileGauche.size() + pileDroite.size();
        if (total == 0) return 0;
        int voitures = 0;
        for (Vehicule v : pileGauche) if (v instanceof Voiture) voitures++;
        for (Vehicule v : pileDroite) if (v instanceof Voiture) voitures++;
        return (double) voitures / total * 100;
    }

    public void chercher(Voyageur p) {
        for (Vehicule v : pileGauche) {
            if (v instanceof Voiture && ((Voiture) v).getPassagers().contains(p)) {
                System.out.println(p.getNom() + " est passager dans " + v.getImmatriculation() + " (pile gauche)");
                return;
            }
            if (v.getConducteur() != null && v.getConducteur().equals(p)) {
                System.out.println(p.getNom() + " est conducteur de " + v.getImmatriculation() + " (pile gauche)");
                return;
            }
        }
        for (Vehicule v : pileDroite) {
            if (v instanceof Voiture && ((Voiture) v).getPassagers().contains(p)) {
                System.out.println(p.getNom() + " est passager dans " + v.getImmatriculation() + " (pile droite)");
                return;
            }
            if (v.getConducteur() != null && v.getConducteur().equals(p)) {
                System.out.println(p.getNom() + " est conducteur de " + v.getImmatriculation() + " (pile droite)");
                return;
            }
        }
        System.out.println(p.getNom() + " non trouvé sur le ferry.");
    }

    public static void main(String[] args) throws Exception {
        CarFerry ferry = new CarFerry("SeaShip", "FERRY-01", 150, 50000, 100, 1000000);

        Conducteur c1 = new Conducteur("Martin", "Paul", "15/06/1985", "Paris", "2026-04-10", "PERM001");
        Conducteur c2 = new Conducteur("Dupont", "Marie", "20/03/1990", "Lyon", "2026-04-10", "PERM002");

        Voiture v1 = new Voiture("Peugeot 208", "AB-123-CD", 4.0, 1200, 4);
        v1.changeConducteur(c1);
        v1.allerAlaPompe(50);

        Voyageur voyageur1 = new Voyageur("Leclerc", "Sophie", "10/04/1995", "Marseille", "2026-04-10");
        v1.monter(voyageur1);

        Camion cam1 = new Camion("Renault T", "XY-456-ZT", 12.0, 8000);
        cam1.changeConducteur(c2);
        cam1.ajouter(new Colis("Marchandise A", 500));
        cam1.ajouter(new Colis("Marchandise B", 300));
        cam1.allerAlaPompe(200);

        ferry.embarquer(v1);
        ferry.embarquer(cam1);

        System.out.println("=== Etat du ferry ===");
        System.out.println("Poids total : " + ferry.poidsCarFerry() + " kg");
        System.out.println("Proportion voitures : " + ferry.propVoiture() + "%");
        ferry.chercher(voyageur1);
        ferry.chercher(c1);
    }
}
