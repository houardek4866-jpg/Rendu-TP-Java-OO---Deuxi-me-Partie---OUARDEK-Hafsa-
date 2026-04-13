public class Paie {

    
    public static void afficherStats(Employe[] tab) {
        double total = 0;
        System.out.println("=== ÉTAT DE LA PAIE HEBDOMADAIRE ===");
        for (Employe e : tab) {
            if (e != null) {
                System.out.println("Employé : " + e.getNom() + " (Matricule: " + e.getMatricule() + ")");
                System.out.println(" > Salaire : " + e.getSalaire() + " €");
                System.out.println("------------------------------------");
                total += e.getSalaire();
            }
        }
        System.out.println("MASSE SALARIALE TOTALE : " + total + " €");
    }

    public static void main(String[] args) {
        
        Employe[] employes = new Employe[7];

        
        Commercial c1 = new Commercial(1, "Alice", "Paris");
        c1.setSalaire(1200.0);
        employes[0] = c1;
        
        employes[1] = new Commercial(2, "Bob", "Lyon", 1100.0);
        employes[2] = new Commercial(3, "Charlie", "Marseille", 1150.0);

        
        employes[3] = new EmployeHoraire(4, "Damien", "Lille", 35, 20.0);
        employes[4] = new EmployeHoraire(5, "Eva", "Nantes", 39, 22.5);

        
        employes[5] = new EmployeJournalier(6, "Farid", "Bordeaux", 5, 150.0);
        employes[6] = new EmployeJournalier(7, "Gisèle", "Strasbourg", 4, 160.0);

    
        afficherStats(employes);
    }
}