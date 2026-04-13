public abstract class Personne {
    protected String nom;
    protected String prenom;
    protected String dateNaissance;
    protected String adresse;

    public Personne(String nom, String prenom, String dateNaissance, String adresse) {
        this.nom = nom;
        this.prenom = prenom;
        this.dateNaissance = dateNaissance;
        this.adresse = adresse;
    }

    public abstract void voyager();

    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
    public String getDateNaissance() { return dateNaissance; }
    public String getAdresse() { return adresse; }

    public int getAge() {
        int anneeNaissance = Integer.parseInt(dateNaissance.split("/")[2]);
        return 2026 - anneeNaissance;
    }

    @Override
    public String toString() {
        return nom + " " + prenom + " (né le " + dateNaissance + ")";
    }
}
