package modele;

public class Livre extends Document {

    private String auteur;
    private int nbPages;

    public Livre(String code, String titre, int annee, String auteur, int nbPages) {
        super(code, titre, annee); // appelle le constructeur de Document
        this.auteur = auteur;
        this.nbPages = nbPages;
    }

    @Override
    public int getDureeEmpruntJours() {
        return 21; // un livre s'emprunte 3 semaines
    }

    @Override
    public String getType() {
        return "Livre";
    }

    @Override
    public String toString() {
        return super.toString() + " - auteur : " + auteur + ", " + nbPages + " pages";
    }
}
