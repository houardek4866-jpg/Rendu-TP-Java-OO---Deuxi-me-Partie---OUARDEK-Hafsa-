public class Paie {
    public static void main(String[] args) {
        EmployePME[] employes = new EmployePME[7];

        employes[0] = new Commercial("COM001", "Alami", "Rabat", 3000);
        employes[1] = new Commercial("COM002", "Bennani", "Casablanca", 3500);
        employes[2] = new Commercial("COM003", "Chraibi", "Fes");
        employes[2].setSalaire(4000);

        employes[3] = new EmployeHoraire("HOR001", "Dahbi", "Meknes", 50, 40);
        employes[4] = new EmployeHoraire("HOR002", "El Fassi", "Agadir");
        employes[4].setSalaire(45, 35);

        employes[5] = new EmployeForfait("FOR001", "Ghali", "Oujda", 250, 5);
        employes[6] = new EmployeForfait("FOR002", "Hamid", "Tanger");
        employes[6].setSalaire(300, 4);

        double masseSalariale = 0;
        System.out.println("=== Salaires hebdomadaires ===");
        for (EmployePME e : employes) {
            System.out.println(e);
            masseSalariale += e.getSalaire();
        }
        System.out.println("\nMasse salariale hebdomadaire totale : "
                + String.format("%.2f", masseSalariale) + " DH");
    }
}
