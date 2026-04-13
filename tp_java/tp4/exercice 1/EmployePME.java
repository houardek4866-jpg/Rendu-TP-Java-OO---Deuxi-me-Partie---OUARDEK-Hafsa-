public abstract class EmployePME {
    private String matricule;
    private String nom;
    private String adresse;
    protected double salaire;

    public EmployePME(String matricule, String nom, String adresse) {
        this.matricule = matricule;
        this.nom = nom;
        this.adresse = adresse;
        this.salaire = 0;
    }

    public abstract void setSalaire(double... params);

    public String getMatricule() { return matricule; }
    public String getNom() { return nom; }
    public String getAdresse() { return adresse; }
    public double getSalaire() { return salaire; }

    @Override
    public String toString() {
        return "Matricule: " + matricule + " | Nom: " + nom
                + " | Adresse: " + adresse
                + " | Salaire hebdo: " + String.format("%.2f", salaire) + " DH";
    }
}
