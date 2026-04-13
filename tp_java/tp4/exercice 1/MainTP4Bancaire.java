import java.util.ArrayList;
import java.util.Comparator;

public class MainTP4Bancaire {
    public static void main(String[] args) {
        System.out.println("===== APPLICATION BANCAIRE =====");

        Agence agence = new Agence("12 Avenue Hassan II, Casablanca");
        System.out.println("Agence créée : " + agence);

        // Client 1 : un compte epargne (solde 1000)
        ClientBanque c1 = new ClientBanque("Alaoui", "Mohamed", "Rabat", agence);
        CompteEpargne ce1 = new CompteEpargne(c1, agence, 1000.0);
        c1.ajouterCompte(ce1);

        // Client 2 : un compte payant (solde 2500)
        ClientBanque c2 = new ClientBanque("Benali", "Fatima", "Casablanca", agence);
        ComptePayant cp1 = new ComptePayant(c2, agence, 2500.0);
        c2.ajouterCompte(cp1);

        // Client 3 : deux comptes payants (0 et 3000)
        ClientBanque c3 = new ClientBanque("Chraibi", "Youssef", "Fes", agence);
        ComptePayant cp2 = new ComptePayant(c3, agence, 0.0);
        ComptePayant cp3 = new ComptePayant(c3, agence, 3000.0);
        c3.ajouterCompte(cp2);
        c3.ajouterCompte(cp3);

        // Client 4 : un compte epargne (2300) et un payant (0)
        ClientBanque c4 = new ClientBanque("Dahbi", "Amina", "Marrakech", agence);
        CompteEpargne ce2 = new CompteEpargne(c4, agence, 2300.0);
        ComptePayant cp4 = new ComptePayant(c4, agence, 0.0);
        c4.ajouterCompte(ce2);
        c4.ajouterCompte(cp4);

        agence.addClient(c1);
        agence.addClient(c2);
        agence.addClient(c3);
        agence.addClient(c4);

        System.out.println("\n===== OPERATIONS =====");

        System.out.println("\n-- Dépôts --");
        ce1.deposer(500);
        System.out.println("ce1 après dépôt 500 : " + ce1);
        cp1.deposer(1000);
        System.out.println("cp1 après dépôt 1000 (frais 5 DH) : " + cp1);
        cp3.deposer(500);
        System.out.println("cp3 après dépôt 500 (frais 5 DH) : " + cp3);

        System.out.println("\n-- Retraits --");
        cp1.retirer(200);
        System.out.println("cp1 après retrait 200 (frais 5 DH) : " + cp1);
        ce2.retirer(300);
        System.out.println("ce2 après retrait 300 : " + ce2);

        System.out.println("\n===== CALCUL DES INTERETS (comptes épargne) =====");
        System.out.println("Avant : " + ce1.getSolde() + " DH | " + ce2.getSolde() + " DH");
        agence.appliquerCalculInterets();
        System.out.println("Après : " + ce1.getSolde() + " DH | " + ce2.getSolde() + " DH");

        System.out.println("\n===== LISTE DES CLIENTS ET COMPTES =====");
        for (ClientBanque c : agence.getClients()) {
            System.out.println(c);
            System.out.println();
        }

        agence.afficherComptesEpargne();
        agence.afficherComptesPayants();

        System.out.println("\n===== SOLDE TOTAL PAR CLIENT =====");
        for (ClientBanque c : agence.getClients()) {
            System.out.printf("%-20s -> %.2f DH%n",
                    c.getNom() + " " + c.getPrenom(), c.getSoldeTotal());
        }

        System.out.println("\n===== CLASSEMENT PAR SOLDE TOTAL DECROISSANT =====");
        ArrayList<ClientBanque> classement = new ArrayList<>(agence.getClients());
        classement.sort(Comparator.comparingDouble(ClientBanque::getSoldeTotal).reversed());
        int rang = 1;
        for (ClientBanque c : classement) {
            System.out.printf("%d. %-20s -> %.2f DH%n",
                    rang++, c.getNom() + " " + c.getPrenom(), c.getSoldeTotal());
        }
    }
}
