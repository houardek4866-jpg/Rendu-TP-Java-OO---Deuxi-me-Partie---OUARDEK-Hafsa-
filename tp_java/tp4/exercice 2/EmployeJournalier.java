public class EmployeJournalier extends Employe {

    public EmployeJournalier(int matricule, String nom, String adresse) {
        super(matricule, nom, adresse);
    }

    public EmployeJournalier(int matricule, String nom, String adresse, int jours, double tarifJournalier) {
        super(matricule, nom, adresse);
        setSalaire(jours, tarifJournalier);
    }

    public void setSalaire(int jours, double tarifJournalier) {
        this.salaire = jours * tarifJournalier;
    }
}