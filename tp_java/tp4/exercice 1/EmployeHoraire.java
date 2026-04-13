public class EmployeHoraire extends EmployePME {
    private double tarifHoraire;
    private double heuresTravaillees;

    public EmployeHoraire(String matricule, String nom, String adresse) {
        super(matricule, nom, adresse);
    }

    public EmployeHoraire(String matricule, String nom, String adresse,
                          double tarifHoraire, double heuresTravaillees) {
        super(matricule, nom, adresse);
        setSalaire(tarifHoraire, heuresTravaillees);
    }

    @Override
    public void setSalaire(double... params) {
        if (params.length == 2) {
            this.tarifHoraire = params[0];
            this.heuresTravaillees = params[1];
            this.salaire = tarifHoraire * heuresTravaillees;
        }
    }

    @Override
    public String toString() {
        return "[Horaire] " + super.toString()
                + " | Tarif: " + tarifHoraire + " DH/h | Heures: " + heuresTravaillees;
    }
}
