public class Colis {
    private String description;
    private double poids;

    public Colis(String description, double poids) {
        this.description = description;
        this.poids = poids;
    }

    public String getDescription() { return description; }
    public double getPoids() { return poids; }

    @Override
    public String toString() {
        return "Colis[" + description + ", " + poids + "kg]";
    }
}
