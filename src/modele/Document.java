package modele;

/**
 * Classe abstraite : un "document" en général n'existe pas,
 * on crée toujours un Livre, un DVD ou un CD.
 * Elle regroupe ce qui est commun à tous les documents.
 */
public abstract class Document {

    private String code;       // identifiant unique, ex : "L1", "D2"
    private String titre;
    private int annee;
    private boolean disponible; // true = en rayon, false = emprunté

    public Document(String code, String titre, int annee) {
        this.code = code;
        this.titre = titre;
        this.annee = annee;
        this.disponible = true; // un nouveau document est disponible
    }

    // Méthode abstraite : chaque type de document a sa propre durée d'emprunt
    public abstract int getDureeEmpruntJours();

    // Méthode abstraite : chaque type renvoie son nom ("Livre", "DVD", "CD")
    public abstract String getType();

    public String getCode() {
        return code;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public int getAnnee() {
        return annee;
    }

    public void setAnnee(int annee) {
        this.annee = annee;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    @Override
    public String toString() {
        String etat;
        if (disponible) {
            etat = "disponible";
        } else {
            etat = "emprunté";
        }
        return "[" + code + "] " + getType() + " - " + titre + " (" + annee + ") - " + etat;
    }
}
