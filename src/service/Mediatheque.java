package service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;

import modele.Adherent;
import modele.Document;
import modele.Emprunt;

/**
 * Contient toutes les données (collections) et la logique métier.
 * Main ne fait que l'affichage du menu et les saisies.
 */
public class Mediatheque {

    // HashMap : on retrouve un document directement par son code (clé unique)
    private HashMap<String, Document> documents = new HashMap<>();
    // HashMap : on retrouve un adhérent directement par son numéro
    private HashMap<Integer, Adherent> adherents = new HashMap<>();
    // ArrayList : liste ordonnée de tous les emprunts (historique)
    private ArrayList<Emprunt> emprunts = new ArrayList<>();

    private int prochainNumeroAdherent = 1;

    // ===================== DOCUMENTS =====================

    public boolean ajouterDocument(Document doc) {
        if (documents.containsKey(doc.getCode())) {
            return false; // code déjà utilisé
        }
        documents.put(doc.getCode(), doc);
        return true;
    }

    public boolean codeExiste(String code) {
        return documents.containsKey(code);
    }

    public Document chercherDocumentParCode(String code) {
        return documents.get(code); // renvoie null si le code n'existe pas
    }

    public ArrayList<Document> chercherDocumentsParTitre(String motCle) {
        ArrayList<Document> resultats = new ArrayList<>();
        for (Document doc : documents.values()) {
            if (doc.getTitre().toLowerCase().contains(motCle.toLowerCase())) {
                resultats.add(doc);
            }
        }
        return resultats;
    }

    public void afficherDocuments() {
        if (documents.isEmpty()) {
            System.out.println("Aucun document enregistré.");
            return;
        }
        for (Document doc : documents.values()) {
            afficherDocument(doc);
        }
    }

    // Méthode polymorphe : reçoit un Document, mais affiche selon le vrai type (Livre, DVD, CD)
    public void afficherDocument(Document doc) {
        System.out.println(doc + " | durée d'emprunt : " + doc.getDureeEmpruntJours() + " jours");
    }

    public String supprimerDocument(String code) {
        Document doc = documents.get(code);
        if (doc == null) {
            return "Aucun document avec le code " + code + ".";
        }
        if (!doc.isDisponible()) {
            return "Impossible : ce document est actuellement emprunté.";
        }
        documents.remove(code);
        return "Document supprimé.";
    }

    // ===================== ADHERENTS =====================

    public Adherent ajouterAdherent(String nom, String prenom) {
        Adherent a = new Adherent(prochainNumeroAdherent, nom, prenom);
        adherents.put(a.getNumero(), a);
        prochainNumeroAdherent++;
        return a;
    }

    public Adherent chercherAdherent(int numero) {
        return adherents.get(numero);
    }

    public void afficherAdherents() {
        if (adherents.isEmpty()) {
            System.out.println("Aucun adhérent enregistré.");
            return;
        }
        for (Adherent a : adherents.values()) {
            System.out.println(a);
        }
    }

    public String supprimerAdherent(int numero) {
        Adherent a = adherents.get(numero);
        if (a == null) {
            return "Aucun adhérent avec le numéro " + numero + ".";
        }
        if (a.getNbEmpruntsEnCours() > 0) {
            return "Impossible : cet adhérent a encore des emprunts en cours.";
        }
        adherents.remove(numero);
        return "Adhérent supprimé.";
    }

    // ===================== EMPRUNTS =====================

    public String emprunter(int numeroAdherent, String code, LocalDate dateEmprunt) {
        Adherent a = adherents.get(numeroAdherent);
        if (a == null) {
            return "Refusé : adhérent introuvable.";
        }
        Document doc = documents.get(code);
        if (doc == null) {
            return "Refusé : document introuvable.";
        }
        if (!doc.isDisponible()) {
            return "Refusé : le document est déjà emprunté.";
        }
        if (!a.peutEmprunter()) {
            return "Refusé : l'adhérent a déjà " + Adherent.MAX_EMPRUNTS + " emprunts en cours.";
        }

        Emprunt e = new Emprunt(a, doc, dateEmprunt);
        emprunts.add(e);
        doc.setDisponible(false);
        a.ajouterEmprunt();
        return "Emprunt enregistré. Retour prévu le " + e.getDateRetourPrevue() + ".";
    }

    public String retourner(String code, LocalDate dateRetour) {
        for (Emprunt e : emprunts) {
            if (e.estEnCours() && e.getDocument().getCode().equals(code)) {
                long retard = e.getJoursDeRetard(dateRetour);
                e.terminer(dateRetour);
                e.getDocument().setDisponible(true);
                e.getAdherent().retirerEmprunt();
                if (retard > 0) {
                    return "Retour enregistré, avec " + retard + " jour(s) de retard.";
                }
                return "Retour enregistré, dans les temps.";
            }
        }
        return "Aucun emprunt en cours pour le code " + code + ".";
    }

    public void afficherEmpruntsEnCours() {
        boolean trouve = false;
        for (Emprunt e : emprunts) {
            if (e.estEnCours()) {
                System.out.println(e);
                trouve = true;
            }
        }
        if (!trouve) {
            System.out.println("Aucun emprunt en cours.");
        }
    }

    public void afficherEmpruntsEnRetard(LocalDate aujourdhui) {
        boolean trouve = false;
        for (Emprunt e : emprunts) {
            if (e.estEnRetard(aujourdhui)) {
                System.out.println(e + " -> " + e.getJoursDeRetard(aujourdhui) + " jour(s) de retard");
                trouve = true;
            }
        }
        if (!trouve) {
            System.out.println("Aucun emprunt en retard.");
        }
    }
}
