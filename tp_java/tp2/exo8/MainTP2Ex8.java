public class MainTP2Ex8 {
    public static void main(String[] args) {
        System.out.println("===== TEST ETUDIANT & CLASSE (static + tableau) =====");

        EtudiantEx8 e1 = new EtudiantEx8("Alaoui", "Mohamed", 14.0, 16.0, 12.0);
        EtudiantEx8 e2 = new EtudiantEx8("Benali", "Fatima",  18.0, 17.0, 15.0);
        EtudiantEx8 e3 = new EtudiantEx8("Chraibi", "Youssef", 10.0, 11.0, 9.0);
        EtudiantEx8 e4 = new EtudiantEx8("Dahbi", "Amina", 13.0, 14.0, 12.0);

        System.out.println("\n-- Moyennes individuelles --");
        System.out.println("Moyenne e1 : " + e1.calculerMoyenne());
        System.out.println("Moyenne e2 : " + e2.calculerMoyenne());
        System.out.println("Moyenne e3 : " + e3.calculerMoyenne());
        System.out.println("Moyenne e4 : " + e4.calculerMoyenne());

        ClasseEx8 classe = new ClasseEx8();
        classe.ajouterEtudiant(e1);
        classe.ajouterEtudiant(e2);
        classe.ajouterEtudiant(e3);
        classe.ajouterEtudiant(e4);

        System.out.println("\n-- Liste des étudiants de la classe --");
        classe.afficherClasse();

        System.out.println("\n-- Tenter d'ajouter dans une classe pleine (30 max) --");
        ClasseEx8 petiteClasse = new ClasseEx8();
        for (int i = 0; i < 31; i++) {
            petiteClasse.ajouterEtudiant(new EtudiantEx8("Nom" + i, "Prenom" + i, 10, 10, 10));
        }
    }
}
