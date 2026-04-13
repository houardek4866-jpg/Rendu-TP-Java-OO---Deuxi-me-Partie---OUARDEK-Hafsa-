public class Voyageur extends Personne {
    private String dateVoyage;

    public Voyageur(String nom, String prenom, String dateNaissance, String adresse, String dateVoyage) {
        super(nom, prenom, dateNaissance, adresse);
        this.dateVoyage = dateVoyage;
    }

    public String getDateVoyage() { return dateVoyage; }
    public void setDateVoyage(String dateVoyage) { this.dateVoyage = dateVoyage; }

    @Override
    public void voyager() {
        System.out.println(nom + " " + prenom + " voyage le " + dateVoyage);
    }

    @Override
    public String toString() {
        return super.toString() + " | Date voyage: " + dateVoyage;
    }
}
