public class MainTP3Ferry {
    public static void main(String[] args) {
        System.out.println("===== TEST SYSTEME CARFERRY =====");

        // --- Conducteurs ---
        Conducteur cond1 = new Conducteur("Martin", "Paul", "15/06/1985", "Paris", "2026-04-10", "PERM-001");
        Conducteur cond2 = new Conducteur("Dupont", "Marie", "20/03/1990", "Lyon", "2026-04-10", "PERM-002");
        Conducteur condMineur = new Conducteur("Jeune", "Lucas", "01/01/2012", "Nice", "2026-04-10", "PERM-INVL");

        System.out.println("\n-- Test obtenirPermis --");
        try { cond1.obtenirPermis(); } catch (Exception e) { System.out.println(e.getMessage()); }
        try { condMineur.obtenirPermis(); } catch (Exception e) { System.out.println("ERREUR: " + e.getMessage()); }

        // --- Voyageurs ---
        Voyageur v1 = new Voyageur("Leclerc", "Sophie", "10/04/1995", "Marseille", "2026-04-10");
        Voyageur v2 = new Voyageur("Moreau", "Luc", "05/07/1988", "Bordeaux", "2026-04-10");
        v1.voyager();
        v2.voyager();

        // --- Colis ---
        Colis c1 = new Colis("Electronique", 200.0);
        Colis c2 = new Colis("Alimentaire", 500.0);
        Colis c3 = new Colis("Textile", 150.0);

        // --- Voiture ---
        System.out.println("\n-- Test Voiture --");
        Voiture voiture1 = new Voiture("Peugeot 308", "AA-100-BB", 4.2, 1300, 4);
        voiture1.changeConducteur(cond1);
        voiture1.allerAlaPompe(60);
        try {
            voiture1.monter(v1);
            voiture1.monter(v2);
            System.out.println("Passagers dans voiture1 : " + voiture1.getPassagers().size());
            System.out.println(voiture1);
        } catch (Exception e) { System.out.println("ERREUR: " + e.getMessage()); }

        System.out.println("Poids voiture1 : " + voiture1.getPoids() + " kg");

        System.out.println("\n-- Test rouler --");
        try {
            voiture1.rouler(100, 6);
            System.out.println("Voiture a roulé 100 km. Carburant restant : " + voiture1.getReserveCarburant() + " L");
        } catch (Exception e) { System.out.println("ERREUR: " + e.getMessage()); }

        // --- Camion ---
        System.out.println("\n-- Test Camion --");
        Camion camion1 = new Camion("Renault Trucks T", "XY-200-ZT", 12.0, 8500);
        camion1.changeConducteur(cond2);
        camion1.allerAlaPompe(300);
        System.out.println("Ajout colis 1 : " + camion1.ajouter(c1) + " colis");
        System.out.println("Ajout colis 2 : " + camion1.ajouter(c2) + " colis");
        System.out.println("Ajout colis 3 : " + camion1.ajouter(c3) + " colis");
        System.out.println(camion1);
        System.out.println("Poids total camion : " + camion1.getPoids() + " kg");

        System.out.println("Retirer colis 2 : " + camion1.retirer(c2));
        System.out.println(camion1);

        // --- CarFerry ---
        System.out.println("\n===== TEST CARFERRY =====");
        CarFerry ferry = new CarFerry("Normandie Express", "FERRY-01", 200, 80000, 150, 2000000);
        ferry.allerAlaPompe(10000);

        Conducteur condFerry = new Conducteur("Capitaine", "Dupré", "10/01/1970", "Cherbourg", "2026-04-10", "PERM-CAP");
        ferry.changeConducteur(condFerry);

        try {
            ferry.embarquer(voiture1);
            System.out.println("Voiture1 embarquée.");
            ferry.embarquer(camion1);
            System.out.println("Camion1 embarqué.");
        } catch (Exception e) { System.out.println("ERREUR embarquement: " + e.getMessage()); }

        System.out.println("\nPoids total ferry : " + ferry.poidsCarFerry() + " kg");
        System.out.println("Proportion voitures : " + ferry.propVoiture() + "%");

        System.out.println("\n-- Recherche de passagers --");
        ferry.chercher(v1);
        ferry.chercher(cond1);
        ferry.chercher(v2);

        System.out.println("\n-- Débarquement voiture1 --");
        try {
            ferry.debarquer(voiture1);
            System.out.println("Voiture1 débarquée.");
            System.out.println("Proportion voitures après : " + ferry.propVoiture() + "%");
        } catch (Exception e) { System.out.println("ERREUR débarquement: " + e.getMessage()); }

        System.out.println("\n-- Voiture sans conducteur --");
        Voiture voiture2 = new Voiture("Renault Clio", "CC-300-DD", 3.9, 1100, 4);
        try {
            voiture2.rouler(50, 5);
        } catch (Exception e) { System.out.println("ERREUR: " + e.getMessage()); }
    }
}
