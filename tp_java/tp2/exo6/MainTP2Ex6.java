public class MainTP2Ex6 {
    public static void main(String[] args) {
        System.out.println("===== TEST INDIVIDU =====");

        Individu i1 = new Individu("Alaoui", "Mohamed", "mohamed@mail.com");
        Individu i2 = new Individu("Benali", "Fatima", "fatima@mail.com");
        Individu i3 = new Individu("Chraibi", "Youssef", "youssef@mail.com");

        System.out.println("\n-- toString() --");
        System.out.println(i1);
        System.out.println(i2);
        System.out.println(i3);

        System.out.println("\n-- Nombre d'objets créés --");
        System.out.println("Nombre de personnes : " + Individu.getNombrePersonnes());

        System.out.println("\n-- Liste complète --");
        Individu.afficherListe();

        System.out.println("\n-- Modification et vérification --");
        i1.setEmail("nouveau@mail.com");
        System.out.println("Nouvel email i1 : " + i1.getEmail());
        System.out.println(i1);
    }
}
