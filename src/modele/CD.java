package modele;

public class CD extends Document {

    private String artiste;
    private int nbPistes;

    public CD(String code, String titre, int annee, String artiste, int nbPistes) {
        super(code, titre, annee);
        this.artiste = artiste;
        this.nbPistes = nbPistes;
    }

    @Override
    public int getDureeEmpruntJours() {
        return 14; // un CD s'emprunte 2 semaines
    }

    @Override
    public String getType() {
        return "CD";
    }

    @Override
    public String toString() {
        return super.toString() + " - artiste : " + artiste + ", " + nbPistes + " pistes";
    }
}
