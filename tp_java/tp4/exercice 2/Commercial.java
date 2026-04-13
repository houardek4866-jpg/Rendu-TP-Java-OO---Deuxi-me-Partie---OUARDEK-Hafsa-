public class Commercial extends Employe {

    public Commercial(int matricule, String nom, String adresse) {
        super(matricule, nom, adresse);
    }

    public Commercial(int matricule, String nom, String adresse, double fixe) {
        super(matricule, nom, adresse);
        setSalaire(fixe);
    }

    public void setSalaire(double fixe) {
        this.salaire = fixe;
    }
}