public class Vehicule {
    protected String modele;
    protected String immatriculation;
    protected double kilometrage;
    protected double poidsVide;
    protected double longueur;
    protected double reserveCarburant;
    protected Conducteur conducteur;

    public Vehicule(String modele, String immatriculation, double longueur, double poidsVide) {
        this.modele = modele;
        this.immatriculation = immatriculation;
        this.longueur = longueur;
        this.poidsVide = poidsVide;
        this.kilometrage = 0;
        this.reserveCarburant = 0;
        this.conducteur = null;
    }

    public String getModele() { return modele; }
    public String getImmatriculation() { return immatriculation; }
    public double getKilometrage() { return kilometrage; }
    public double getLongueur() { return longueur; }
    public double getReserveCarburant() { return reserveCarburant; }
    public Conducteur getConducteur() { return conducteur; }

    public void changeConducteur(Conducteur c) {
        this.conducteur = c;
    }

    public double getPoids() {
        double poids = poidsVide + reserveCarburant;
        if (conducteur != null) poids += 75;
        return poids;
    }

    public float allerAlaPompe(float quantite) {
        reserveCarburant += quantite;
        return (float) reserveCarburant;
    }

    public void rouler(float distance, float tauxConsommation) throws Exception {
        if (conducteur == null) throw new Exception("Pas de conducteur assigné !");
        double carburantNecessaire = distance * tauxConsommation / 100.0;
        if (reserveCarburant < carburantNecessaire) throw new Exception("Carburant insuffisant !");
        reserveCarburant -= carburantNecessaire;
        kilometrage += distance;
    }

    @Override
    public String toString() {
        return "Véhicule[" + modele + " | " + immatriculation + " | " + longueur + "m"
                + " | Conducteur: " + (conducteur != null ? conducteur.getNom() : "aucun") + "]";
    }
}
