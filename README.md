# Médiathèque — Projet fil rouge Java

Application console qui informatise la gestion d'une médiathèque : documents, adhérents et emprunts.

## Fonctionnalités
- Ajouter, afficher, rechercher (par code ou par titre), modifier et supprimer des documents (Livre, DVD, CD)
- Ajouter, afficher et supprimer des adhérents
- Enregistrer un emprunt et un retour
- Vérifier la disponibilité d'un document
- Afficher les emprunts en cours et les emprunts en retard

## Lancer le programme
Dans Eclipse : clic droit sur `src/main/Main.java` > Run As > Java Application.

En ligne de commande, depuis le dossier du projet :
```
javac -d bin src/modele/*.java src/service/*.java src/main/*.java
java -cp bin main.Main
```

## Règles métier
- Un document emprunté n'est plus disponible jusqu'à son retour.
- Un adhérent peut avoir au maximum 3 emprunts en cours.
- Durée d'emprunt : Livre 21 jours, DVD 7 jours, CD 14 jours.
- Un emprunt est en retard quand la date du jour dépasse la date de retour prévue.
- Impossible de supprimer un document emprunté ou un adhérent ayant des emprunts en cours.
- Saisies contrôlées : nombres entiers, champs non vides, année valide, valeurs positives.

## Organisation
- `main` : `Main` (menu et saisies)
- `modele` : `Document` (abstraite), `Livre`, `DVD`, `CD`, `Adherent`, `Emprunt`
- `service` : `Mediatheque` (collections et logique métier)
