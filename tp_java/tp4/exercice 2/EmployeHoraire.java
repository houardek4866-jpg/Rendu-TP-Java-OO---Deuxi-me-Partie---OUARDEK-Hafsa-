public class EmployeHoraire extends Employe {
    
    public EmployeHoraire(int matricule, String nom, String adresse) {
        super(matricule, nom, adresse);
    }

    public EmployeHoraire(int matricule, String nom, String adresse, int heures, double tarif) {
        super(matricule, nom, adresse);
        setSalaire(heures, tarif);
    }

    public void setSalaire(int heures, double tarif) {
        this.salaire = heures * tarif;
    }
}