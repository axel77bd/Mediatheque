package main;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Scanner;

import modele.Adherent;
import modele.CD;
import modele.DVD;
import modele.Document;
import modele.Livre;
import service.Mediatheque;

public class Main {

    static Scanner scanner = new Scanner(System.in);
    static Mediatheque mediatheque = new Mediatheque();

    public static void main(String[] args) {
        System.out.println("=== Bienvenue dans l'application Médiathèque ===");
        chargerDonneesExemple();

        int choix;
        do {
            afficherMenu();
            choix = lireEntier("Votre choix : ");
            switch (choix) {
                case 1: ajouterDocument(); break;
                case 2: mediatheque.afficherDocuments(); break;
                case 3: rechercherDocument(); break;
                case 4: modifierDocument(); break;
                case 5: supprimerDocument(); break;
                case 6: ajouterAdherent(); break;
                case 7: mediatheque.afficherAdherents(); break;
                case 8: supprimerAdherent(); break;
                case 9: emprunter(); break;
                case 10: retourner(); break;
                case 11: mediatheque.afficherEmpruntsEnCours(); break;
                case 12: mediatheque.afficherEmpruntsEnRetard(LocalDate.now()); break;
                case 0: System.out.println("Au revoir !"); break;
                default: System.out.println("Choix invalide, recommencez.");
            }
        } while (choix != 0);

        scanner.close();
    }

    static void afficherMenu() {
        System.out.println();
        System.out.println("----------- MENU -----------");
        System.out.println(" 1. Ajouter un document");
        System.out.println(" 2. Afficher les documents");
        System.out.println(" 3. Rechercher un document");
        System.out.println(" 4. Modifier un document");
        System.out.println(" 5. Supprimer un document");
        System.out.println(" 6. Ajouter un adhérent");
        System.out.println(" 7. Afficher les adhérents");
        System.out.println(" 8. Supprimer un adhérent");
        System.out.println(" 9. Emprunter un document");
        System.out.println("10. Retourner un document");
        System.out.println("11. Afficher les emprunts en cours");
        System.out.println("12. Afficher les emprunts en retard");
        System.out.println(" 0. Quitter");
    }

    

    // Si l'utilisateur tape autre chose, on redemande au lieu de planter.
    static int lireEntier(String message) {
        while (true) {
            System.out.print(message);
            String saisie = scanner.nextLine();
            try {
                return Integer.parseInt(saisie.trim());
            } catch (NumberFormatException e) {
                System.out.println("Erreur : veuillez saisir un nombre entier.");
            }
        }
    }

    static int lireEntierPositif(String message) {
        int valeur = lireEntier(message);
        while (valeur <= 0) {
            System.out.println("Erreur : la valeur doit être strictement positive.");
            valeur = lireEntier(message);
        }
        return valeur;
    }

    static String lireTexteNonVide(String message) {
        System.out.print(message);
        String texte = scanner.nextLine().trim();
        while (texte.isEmpty()) {
            System.out.println("Erreur : ce champ ne peut pas être vide.");
            System.out.print(message);
            texte = scanner.nextLine().trim();
        }
        return texte;
    }

    static int lireAnnee(String message) {
        int annee = lireEntier(message);
        int anneeActuelle = LocalDate.now().getYear();
        while (annee < 1450 || annee > anneeActuelle) {
            System.out.println("Erreur : l'année doit être comprise entre 1450 et " + anneeActuelle + ".");
            annee = lireEntier(message);
        }
        return annee;
    }

    // Lit une date au format AAAA-MM-JJ. Entrée vide = aujourd'hui.
    static LocalDate lireDate(String message) {
        while (true) {
            System.out.print(message + " (AAAA-MM-JJ, Entrée = aujourd'hui) : ");
            String saisie = scanner.nextLine().trim();
            if (saisie.isEmpty()) {
                return LocalDate.now();
            }
            try {
                return LocalDate.parse(saisie);
            } catch (DateTimeParseException e) {
                System.out.println("Erreur : date invalide, exemple attendu : 2026-11-15");
            }
        }
    }

    //  DOCUMENTS 

    static void ajouterDocument() {
        System.out.println("Type de document : 1. Livre  2. DVD  3. CD");
        int type = lireEntier("Votre choix : ");
        if (type < 1 || type > 3) {
            System.out.println("Type invalide.");
            return;
        }

        String code = lireTexteNonVide("Code (ex : L4) : ").toUpperCase();
        if (mediatheque.codeExiste(code)) {
            System.out.println("Erreur : ce code existe déjà.");
            return;
        }
        String titre = lireTexteNonVide("Titre : ");
        int annee = lireAnnee("Année : ");

        Document doc;
        if (type == 1) {
            String auteur = lireTexteNonVide("Auteur : ");
            int pages = lireEntierPositif("Nombre de pages : ");
            doc = new Livre(code, titre, annee, auteur, pages);
        } else if (type == 2) {
            String realisateur = lireTexteNonVide("Réalisateur : ");
            int duree = lireEntierPositif("Durée (minutes) : ");
            doc = new DVD(code, titre, annee, realisateur, duree);
        } else {
            String artiste = lireTexteNonVide("Artiste : ");
            int pistes = lireEntierPositif("Nombre de pistes : ");
            doc = new CD(code, titre, annee, artiste, pistes);
        }

        mediatheque.ajouterDocument(doc);
        System.out.println("Document ajouté :");
        mediatheque.afficherDocument(doc);
    }

    static void rechercherDocument() {
        System.out.println("Rechercher par : 1. Code  2. Titre");
        int critere = lireEntier("Votre choix : ");
        if (critere == 1) {
            String code = lireTexteNonVide("Code : ").toUpperCase();
            Document doc = mediatheque.chercherDocumentParCode(code);
            if (doc == null) {
                System.out.println("Aucun document trouvé avec ce code.");
            } else {
                mediatheque.afficherDocument(doc);
            }
        } else if (critere == 2) {
            String motCle = lireTexteNonVide("Mot du titre : ");
            ArrayList<Document> resultats = mediatheque.chercherDocumentsParTitre(motCle);
            if (resultats.isEmpty()) {
                System.out.println("Aucun document ne correspond.");
            } else {
                for (Document doc : resultats) {
                    mediatheque.afficherDocument(doc);
                }
            }
        } else {
            System.out.println("Choix invalide.");
        }
    }

    static void modifierDocument() {
        String code = lireTexteNonVide("Code du document à modifier : ").toUpperCase();
        Document doc = mediatheque.chercherDocumentParCode(code);
        if (doc == null) {
            System.out.println("Aucun document trouvé avec ce code.");
            return;
        }
        System.out.println("Document actuel : " + doc);
        String titre = lireTexteNonVide("Nouveau titre : ");
        int annee = lireAnnee("Nouvelle année : ");
        doc.setTitre(titre);
        doc.setAnnee(annee);
        System.out.println("Document modifié : " + doc);
    }

    static void supprimerDocument() {
        String code = lireTexteNonVide("Code du document à supprimer : ").toUpperCase();
        System.out.println(mediatheque.supprimerDocument(code));
    }

    //  ADHERENTS 

    static void ajouterAdherent() {
        String nom = lireTexteNonVide("Nom : ");
        String prenom = lireTexteNonVide("Prénom : ");
        Adherent a = mediatheque.ajouterAdherent(nom, prenom);
        System.out.println("Adhérent ajouté : " + a);
    }

    static void supprimerAdherent() {
        int numero = lireEntier("Numéro de l'adhérent à supprimer : ");
        System.out.println(mediatheque.supprimerAdherent(numero));
    }

    //  EMPRUNTS 

    static void emprunter() {
        int numero = lireEntier("Numéro de l'adhérent : ");
        String code = lireTexteNonVide("Code du document : ").toUpperCase();
        LocalDate date = lireDate("Date de l'emprunt");
        System.out.println(mediatheque.emprunter(numero, code, date));
    }

    static void retourner() {
        String code = lireTexteNonVide("Code du document rendu : ").toUpperCase();
        LocalDate date = lireDate("Date du retour");
        System.out.println(mediatheque.retourner(code, date));
    }

    // Quelques données pour tester sans tout ressaisir à chaque lancement
    static void chargerDonneesExemple() {
        mediatheque.ajouterDocument(new Livre("L1", "Le Petit Prince", 1943, "Saint-Exupéry", 96));
        mediatheque.ajouterDocument(new Livre("L2", "Les Misérables", 1862, "Victor Hugo", 1500));
        mediatheque.ajouterDocument(new DVD("D1", "Intouchables", 2011, "Nakache et Toledano", 112));
        mediatheque.ajouterDocument(new CD("C1", "Random Access Memories", 2013, "Daft Punk", 13));
        mediatheque.ajouterAdherent("Dupont", "Marie");
        mediatheque.ajouterAdherent("Martin", "Lucas");
    }
}
