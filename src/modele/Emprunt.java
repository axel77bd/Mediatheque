package modele;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Un emprunt relie un Adherent et un Document (relation entre objets).
 */
public class Emprunt {

    private Adherent adherent;
    private Document document;
    private LocalDate dateEmprunt;
    private LocalDate dateRetourPrevue;
    private LocalDate dateRetourReelle; // null tant que le document n'est pas rendu

    public Emprunt(Adherent adherent, Document document, LocalDate dateEmprunt) {
        this.adherent = adherent;
        this.document = document;
        this.dateEmprunt = dateEmprunt;
        // Polymorphisme : getDureeEmpruntJours() donne 21, 7 ou 14 selon le vrai type du document
        this.dateRetourPrevue = dateEmprunt.plusDays(document.getDureeEmpruntJours());
        this.dateRetourReelle = null;
    }

    public boolean estEnCours() {
        return dateRetourReelle == null;
    }

    public void terminer(LocalDate dateRetour) {
        this.dateRetourReelle = dateRetour;
    }

    // Un emprunt est en retard s'il n'est pas rendu et que la date prévue est dépassée
    public boolean estEnRetard(LocalDate aujourdhui) {
        return estEnCours() && aujourdhui.isAfter(dateRetourPrevue);
    }

    public long getJoursDeRetard(LocalDate aujourdhui) {
        if (!estEnRetard(aujourdhui)) {
            return 0;
        }
        return ChronoUnit.DAYS.between(dateRetourPrevue, aujourdhui);
    }

    public Adherent getAdherent() {
        return adherent;
    }

    public Document getDocument() {
        return document;
    }

    public LocalDate getDateRetourPrevue() {
        return dateRetourPrevue;
    }

    @Override
    public String toString() {
        String texte = document.getTitre() + " emprunté par " + adherent.getPrenom() + " " + adherent.getNom()
                + " le " + dateEmprunt + ", retour prévu le " + dateRetourPrevue;
        if (!estEnCours()) {
            texte = texte + " (rendu le " + dateRetourReelle + ")";
        }
        return texte;
    }
}
