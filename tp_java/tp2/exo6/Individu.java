import java.util.ArrayList;

public class Individu {
    private String nom;
    private String prenom;
    private String email;
    private static int nombrePersonnes = 0;
    private static ArrayList<Individu> listePersonnes = new ArrayList<>();

    public Individu(String nom, String prenom, String email) {
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        nombrePersonnes++;
        listePersonnes.add(this);
    }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    @Override
    public String toString() {
        return "Nom: " + nom + " | Prénom: " + prenom + " | Email: " + email;
    }

    public static int getNombrePersonnes() { return nombrePersonnes; }

    public static void afficherListe() {
        System.out.println("=== Liste des personnes ===");
        for (Individu i : listePersonnes) {
            System.out.println(i);
        }
    }

    public static void main(String[] args) {
        Individu i1 = new Individu("Ouardek", "Hafsa", "ouardek@mail.com");
        Individu i2 = new Individu("Ahriz", "amira", "ahriz@mail.com");
        Individu i3 = new Individu("hayday", "sabrine", "haydaay@mail.com");

        System.out.println("Nombre de personnes créées : " + Individu.getNombrePersonnes());
        Individu.afficherListe();
    }
}
