public class EmployeForfait extends EmployePME {
    private double tarifJournalier;
    private int joursTravailles;

    public EmployeForfait(String matricule, String nom, String adresse) {
        super(matricule, nom, adresse);
    }

    public EmployeForfait(String matricule, String nom, String adresse,
                          double tarifJournalier, int joursTravailles) {
        super(matricule, nom, adresse);
        setSalaire(tarifJournalier, joursTravailles);
    }

    @Override
    public void setSalaire(double... params) {
        if (params.length == 2) {
            this.tarifJournalier = params[0];
            this.joursTravailles = (int) params[1];
            this.salaire = tarifJournalier * joursTravailles;
        }
    }

    @Override
    public String toString() {
        return "[Forfait] " + super.toString()
                + " | Tarif/jour: " + tarifJournalier + " DH | Jours: " + joursTravailles;
    }
}
