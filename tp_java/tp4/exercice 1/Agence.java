import java.util.ArrayList;

public class Agence {
    private static int compteur = 0;
    private String identifiant;
    private String adresse;
    private ArrayList<ClientBanque> clients;

    public Agence(String adresse) {
        compteur++;
        this.identifiant = "Agence:" + compteur;
        this.adresse = adresse;
        this.clients = new ArrayList<>();
    }

    public String getIdentifiant() { return identifiant; }
    public String getAdresse() { return adresse; }
    public ArrayList<ClientBanque> getClients() { return clients; }

    public void addClient(ClientBanque client) {
        clients.add(client);
    }

    public void appliquerCalculInterets() {
        for (ClientBanque c : clients) {
            for (CompteBancaire cb : c.getComptes()) {
                if (cb instanceof CompteEpargne) {
                    ((CompteEpargne) cb).calculInteret();
                }
            }
        }
    }

    public void afficherComptesEpargne() {
        System.out.println("\n=== Comptes Epargne ===");
        for (ClientBanque c : clients) {
            for (CompteBancaire cb : c.getComptes()) {
                if (cb instanceof CompteEpargne) {
                    System.out.println("  [" + c.getNom() + "] " + cb);
                }
            }
        }
    }

    public void afficherComptesPayants() {
        System.out.println("\n=== Comptes Payants ===");
        for (ClientBanque c : clients) {
            for (CompteBancaire cb : c.getComptes()) {
                if (cb instanceof ComptePayant) {
                    System.out.println("  [" + c.getNom() + "] " + cb);
                }
            }
        }
    }

    @Override
    public String toString() {
        return identifiant + " | Adresse: " + adresse + " | Clients: " + clients.size();
    }
}
