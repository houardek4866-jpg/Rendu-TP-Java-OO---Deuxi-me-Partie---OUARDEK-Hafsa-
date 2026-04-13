public class CompteEpargne extends CompteBancaire {
    private double tauxInteret = 6;

    public CompteEpargne(ClientBanque proprietaire, Agence agence, double solde) {
        super(proprietaire, agence, solde);
    }

    @Override
    public void deposer(double somme) {
        solde += somme;
    }

    @Override
    public void retirer(double somme) {
        solde -= somme;
    }

    public void calculInteret() {
        solde += solde * tauxInteret / 100;
    }

    public double getTauxInteret() { return tauxInteret; }

    @Override
    public String toString() {
        return super.toString() + " | Type: Epargne | Taux: " + tauxInteret + "%";
    }
}
