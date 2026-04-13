public class Commercial extends EmployePME {
    private double sommeSemaine;

    public Commercial(String matricule, String nom, String adresse) {
        super(matricule, nom, adresse);
    }

    public Commercial(String matricule, String nom, String adresse, double sommeSemaine) {
        super(matricule, nom, adresse);
        setSalaire(sommeSemaine);
    }

    @Override
    public void setSalaire(double... params) {
        if (params.length == 1) {
            this.sommeSemaine = params[0];
            this.salaire = sommeSemaine;
        }
    }

    @Override
    public String toString() {
        return "[Commercial] " + super.toString() + " | Fixe semaine: " + sommeSemaine + " DH";
    }
}
