public class ComptePayant extends CompteBancaire {
    private static final double FRAIS = 5.0;

    public ComptePayant(ClientBanque proprietaire, Agence agence, double solde) {
        super(proprietaire, agence, solde);
    }

    @Override
    public void deposer(double somme) {
        solde += somme - FRAIS;
    }

    @Override
    public void retirer(double somme) {
        solde -= somme + FRAIS;
    }

    @Override
    public String toString() {
        return super.toString() + " | Type: Payant | Frais/opération: " + FRAIS + " DH";
    }
}
