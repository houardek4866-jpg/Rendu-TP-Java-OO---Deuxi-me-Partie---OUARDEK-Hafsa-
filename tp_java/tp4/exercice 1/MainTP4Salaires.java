public class MainTP4Salaires {
    public static void main(String[] args) {
        System.out.println("===== GESTION DES SALAIRES PME =====");

        EmployePME[] employes = new EmployePME[7];

        System.out.println("\n-- Création des commerciaux (3) --");
        employes[0] = new Commercial("COM-001", "Alami", "Rabat", 3000.0);
        employes[1] = new Commercial("COM-002", "Bennani", "Casablanca", 3500.0);
        employes[2] = new Commercial("COM-003", "Chraibi", "Fes");
        employes[2].setSalaire(4000.0);

        System.out.println("\n-- Création des employés horaires (2) --");
        employes[3] = new EmployeHoraire("HOR-001", "Dahbi", "Meknes", 50.0, 40.0);
        employes[4] = new EmployeHoraire("HOR-002", "El Fassi", "Agadir");
        employes[4].setSalaire(45.0, 35.0);

        System.out.println("\n-- Création des employés forfait (2) --");
        employes[5] = new EmployeForfait("FOR-001", "Ghali", "Oujda", 250.0, 5.0);
        employes[6] = new EmployeForfait("FOR-002", "Hamid", "Tanger");
        employes[6].setSalaire(300.0, 4.0);

        System.out.println("\n===== SALAIRES HEBDOMADAIRES =====");
        double masseSalariale = 0;
        for (EmployePME e : employes) {
            System.out.println(e);
            masseSalariale += e.getSalaire();
        }

        System.out.println("\n===== MASSE SALARIALE HEBDOMADAIRE =====");
        System.out.printf("Total : %.2f DH%n", masseSalariale);

        System.out.println("\n===== TEST GETTERS =====");
        System.out.println("Matricule [0] : " + employes[0].getMatricule());
        System.out.println("Nom [3]       : " + employes[3].getNom());
        System.out.println("Adresse [5]   : " + employes[5].getAdresse());
        System.out.println("Salaire [1]   : " + employes[1].getSalaire() + " DH");
    }
}
