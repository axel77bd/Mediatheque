package modele;

public class Adherent {

    public static final int MAX_EMPRUNTS = 3; // règle métier : 3 emprunts maximum en même temps

    private int numero;
    private String nom;
    private String prenom;
    private int nbEmpruntsEnCours;

    public Adherent(int numero, String nom, String prenom) {
        this.numero = numero;
        this.nom = nom;
        this.prenom = prenom;
        this.nbEmpruntsEnCours = 0;
    }

    // Vérifie la règle métier : l'adhérent a-t-il encore le droit d'emprunter ?
    public boolean peutEmprunter() {
        return nbEmpruntsEnCours < MAX_EMPRUNTS;
    }

    public void ajouterEmprunt() {
        nbEmpruntsEnCours++;
    }

    public void retirerEmprunt() {
        if (nbEmpruntsEnCours > 0) {
            nbEmpruntsEnCours--;
        }
    }

    public int getNumero() {
        return numero;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public int getNbEmpruntsEnCours() {
        return nbEmpruntsEnCours;
    }

    @Override
    public String toString() {
        return "Adhérent n°" + numero + " : " + prenom + " " + nom
                + " (" + nbEmpruntsEnCours + "/" + MAX_EMPRUNTS + " emprunts)";
    }
}
