public abstract class Employe {
    protected final int matricule;
    protected String nom;
    protected String adresse;
    protected double salaire;


    public Employe(int matricule, String nom, String adresse) {
        this.matricule = matricule;
        this.nom = nom;
        this.adresse = adresse;
    }

    
    public int getMatricule() { return matricule; }
    public String getNom() { return nom; }
    public String getAdresse() { return adresse; }
    public double getSalaire() { return salaire; }

     public void setNom(String nom) { this.nom = nom; }
    public void setAdresse(String adresse) { this.adresse = adresse; }
}