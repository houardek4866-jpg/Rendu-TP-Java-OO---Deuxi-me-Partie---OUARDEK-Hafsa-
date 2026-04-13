public class EtudiantEx8 {
    private int CNE;
    private String nom;
    private String prenom;
    private double[] notes = new double[3];
    private static int autoIncrement = 1;

    public EtudiantEx8(String nom, String prenom, double note1, double note2, double note3) {
        this.CNE = autoIncrement++;
        this.nom = nom;
        this.prenom = prenom;
        this.notes[0] = note1;
        this.notes[1] = note2;
        this.notes[2] = note3;
    }

    public double calculerMoyenne() {
        return 0.4 * notes[0] + 0.4 * notes[1] + 0.2 * notes[2];
    }

    public void afficher() {
        System.out.printf("%-5d %-15s %-15s %.1f%n", CNE, nom.toUpperCase(), prenom, calculerMoyenne());
    }

    public int getCNE() { return 
        CNE; }
    public String getNom() { 
        return nom; }
    public String getPrenom() { 
        
        return prenom; }

}
