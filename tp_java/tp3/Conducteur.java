public class Conducteur extends Voyageur {
    private String numeroPermis;

    public Conducteur(String nom, String prenom, String dateNaissance, String adresse, String dateVoyage, String numeroPermis) {
        super(nom, prenom, dateNaissance, adresse, dateVoyage);
        this.numeroPermis = numeroPermis;
    }

    public String getNumeroPermis() { return numeroPermis; }

    public void obtenirPermis() throws Exception {
        if (getAge() < 18) {
            throw new Exception("Age non réglementaire : " + getAge() + " ans.");
        }
        System.out.println("Permis accordé : " + numeroPermis);
    }

    @Override
    public String toString() {
        return super.toString() + " | Permis: " + numeroPermis;
    }
}
