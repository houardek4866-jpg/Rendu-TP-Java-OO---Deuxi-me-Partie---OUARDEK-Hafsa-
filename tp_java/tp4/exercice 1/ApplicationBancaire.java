import java.util.ArrayList;
import java.util.Comparator;

public class ApplicationBancaire {
    public static void main(String[] args) {
        Agence agence = new Agence("123 Rue Principale, Casablanca");

        ClientBanque c1 = new ClientBanque("Alaoui", "Mohamed", "Rabat", agence);
        CompteEpargne ce1 = new CompteEpargne(c1, agence, 1000);
        c1.ajouterCompte(ce1);

        ClientBanque c2 = new ClientBanque("Benali", "Fatima", "Casablanca", agence);
        ComptePayant cp1 = new ComptePayant(c2, agence, 2500);
        c2.ajouterCompte(cp1);

        ClientBanque c3 = new ClientBanque("Chraibi", "Youssef", "Fes", agence);
        ComptePayant cp2 = new ComptePayant(c3, agence, 0);
        ComptePayant cp3 = new ComptePayant(c3, agence, 3000);
        c3.ajouterCompte(cp2);
        c3.ajouterCompte(cp3);

        ClientBanque c4 = new ClientBanque("Dahbi", "Amina", "Marrakech", agence);
        CompteEpargne ce2 = new CompteEpargne(c4, agence, 2300);
        ComptePayant cp4 = new ComptePayant(c4, agence, 0);
        c4.ajouterCompte(ce2);
        c4.ajouterCompte(cp4);

        agence.addClient(c1);
        agence.addClient(c2);
        agence.addClient(c3);
        agence.addClient(c4);

        ce1.deposer(500);
        cp1.retirer(200);
        cp3.deposer(1000);

        agence.appliquerCalculInterets();

        System.out.println("=== " + agence + " ===\n");
        System.out.println("--- Liste des clients et leurs comptes ---");
        for (ClientBanque c : agence.getClients()) {
            System.out.println(c);
            System.out.println();
        }

        agence.afficherComptesEpargne();
        agence.afficherComptesPayants();

        System.out.println("\n=== Classement par solde total décroissant ===");
        ArrayList<ClientBanque> classement = new ArrayList<>(agence.getClients());
        classement.sort(Comparator.comparingDouble(ClientBanque::getSoldeTotal).reversed());
        int rang = 1;
        for (ClientBanque c : classement) {
            System.out.println(rang++ + ". " + c.getNom() + " " + c.getPrenom()
                    + " -> " + String.format("%.2f", c.getSoldeTotal()) + " DH");
        }
    }
}
