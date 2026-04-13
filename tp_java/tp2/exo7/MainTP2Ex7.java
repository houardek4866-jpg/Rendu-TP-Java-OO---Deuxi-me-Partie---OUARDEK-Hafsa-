public class MainTP2Ex7 {
    public static void main(String[] args) {
        System.out.println("===== TEST ETUDIANT (2 semestres) =====");

        EtudiantEx7 e1 = new EtudiantEx7("Amine raghibe");
        double[] s1 = {14, 12, 16, 10, 13, 15, 11, 14};
        double[] s2 = {12, 10, 14, 13, 15, 16, 12, 11};
        e1.setSemestre(0, s1);
        e1.setSemestre(1, s2);
        e1.calculerMoyenne();
        e1.afficher();

        System.out.println();

        EtudiantEx7 e2 = new EtudiantEx7("Sara Benani");
        double[] s3 = {8, 9, 7, 10, 6, 8, 11, 9};
        double[] s4 = {10, 8, 9, 7, 11, 8, 9, 10};
        e2.setSemestre(0, s3);
        e2.setSemestre(1, s4);
        e2.calculerMoyenne();
        e2.afficher();

        System.out.println();

        EtudiantEx7 e3 = new EtudiantEx7("Karima bendaida");
        double[] s5 = {12, 12, 12, 12, 12, 12, 12, 12};
        double[] s6 = {12, 12, 12, 12, 12, 12, 12, 12};
        e3.setSemestre(0, s5);
        e3.setSemestre(1, s6);
        e3.calculerMoyenne();
        e3.afficher();
    }
}
