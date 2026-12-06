package modele;

public class DVD extends Document {

    private String realisateur;
    private int dureeMinutes;

    public DVD(String code, String titre, int annee, String realisateur, int dureeMinutes) {
        super(code, titre, annee);
        this.realisateur = realisateur;
        this.dureeMinutes = dureeMinutes;
    }

    @Override
    public int getDureeEmpruntJours() {
        return 7; // un DVD s'emprunte 1 semaine
    }

    @Override
    public String getType() {
        return "DVD";
    }

    @Override
    public String toString() {
        return super.toString() + " - réalisateur : " + realisateur + ", " + dureeMinutes + " min";
    }
}
