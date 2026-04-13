import java.util.ArrayList;

public class ClientBanque {
    private static int compteur = 0;
    private String identifiant;
    private String nom;
    private String prenom;
    private String adresse;
    private Agence agence;
    private ArrayList<CompteBancaire> comptes;

    public ClientBanque(String nom, String prenom, String adresse, Agence agence) {
        compteur++;
        this.identifiant = "Client:" + compteur;
        this.nom = nom;
        this.prenom = prenom;
        this.adresse = adresse;
        this.agence = agence;
        this.comptes = new ArrayList<>();
    }

    public void ajouterCompte(CompteBancaire compte) {
        comptes.add(compte);
    }

    public ArrayList<CompteBancaire> getComptes() { return comptes; }
    public String getIdentifiant() { return identifiant; }
    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
    public String getAdresse() { return adresse; }
    public Agence getAgence() { return agence; }

    public double getSoldeTotal() {
        double total = 0;
        for (CompteBancaire c : comptes) total += c.getSolde();
        return total;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(identifiant).append(" | ").append(nom).append(" ").append(prenom)
          .append(" | Adresse: ").append(adresse).append("\n");
        for (CompteBancaire c : comptes) {
            sb.append("   -> ").append(c).append("\n");
        }
        sb.append("   Solde total: ").append(String.format("%.2f", getSoldeTotal())).append(" DH");
        return sb.toString();
    }
}
