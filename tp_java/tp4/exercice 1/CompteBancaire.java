public abstract class CompteBancaire {
    private static int compteur = 0;
    private String identifiant;
    protected double solde;
    private ClientBanque proprietaire;
    private Agence agence;

    public CompteBancaire(ClientBanque proprietaire, Agence agence, double solde) {
        compteur++;
        this.identifiant = getClass().getSimpleName() + ":" + compteur;
        this.proprietaire = proprietaire;
        this.agence = agence;
        this.solde = solde;
    }

    public String getIdentifiant() { return identifiant; }
    public double getSolde() { return solde; }
    public ClientBanque getProprietaire() { return proprietaire; }
    public Agence getAgence() { return agence; }

    public abstract void deposer(double somme);
    public abstract void retirer(double somme);

    @Override
    public String toString() {
        return identifiant + " | Solde: " + String.format("%.2f", solde) + " DH";
    }
}
