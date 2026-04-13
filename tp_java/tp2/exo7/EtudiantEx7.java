public class EtudiantEx7 {
    private String nom;
    private double[][] semestres = new double[2][8];
    private double moyenne;
    private String resultat;

    public EtudiantEx7(String nom) {
        this.nom = nom;
    }

    public void setSemestre(int sem, double[] notes) {
        for (int i = 0; i < 8; i++) {
            semestres[sem][i] = notes[i];
        }
    }

    public void calculerMoyenne() {
        double somme = 0;
        int count = 0;
        for (int s = 0; s < 2; s++) {
            for (int i = 0; i < 8; i++) {
                somme += semestres[s][i];
                count++;
            }
        }
        moyenne = somme / count;
        resultat = (moyenne < 12) ? "non admis" : "admis";
    }

    public void afficher() {
        System.out.println("Etudiant: " + nom + "| Moyenne: " + moyenne + " | Résultat: " + resultat);
    }

    public static void main(String[] args) {
        EtudiantEx7 e = new EtudiantEx7("Hafsa ");
        double[] s1 = {12, 14, 10, 16, 13, 11, 15, 12};
        double[] s2 = {10, 12, 14, 13, 11, 15, 16, 14};
        e.setSemestre(sem, s2);semestres(sem, s2);(sem, s2);(0, s1);
        e.setSemestre(1, s2);
        e.calculerMoyenne();
        e.afficher();;
    }
}


