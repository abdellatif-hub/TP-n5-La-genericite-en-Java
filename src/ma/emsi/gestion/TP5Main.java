
package ma.emsi.gestion;

import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

public class TP5Main {

    public static void main(String[] args) {

        // =====================================
        // EXERCICE 1 : STOCKAGE GENERIQUE
        // =====================================

        Stockage<Etudiant> etudiants =
                new StockageMemoire<>();

        etudiants.ajouter(new Etudiant(1, "Amina", 15));
        etudiants.ajouter(new Etudiant(2, "Youssef", 9));
        etudiants.ajouter(new Etudiant(3, "Sara", 12.5));
        etudiants.ajouter(new Etudiant(4, "Omar", 14));
        etudiants.ajouter(new Etudiant(5, "Lina", 18));
        etudiants.ajouter(new Etudiant(6, "Karim", 7.5));

        Stockage<String> filieres =
                new StockageMemoire<>();

        filieres.ajouter("Informatique");
        filieres.ajouter("Réseaux");

        System.out.println("===== EXERCICE 1 =====");

        for (Etudiant e : etudiants.lister()) {
            System.out.println(e);
        }

        System.out.println("\nFilières : " + filieres.lister());

        List<Etudiant> copie = etudiants.lister();
        copie.clear();

        System.out.println("Taille copie : " + copie.size());
        System.out.println("Taille stockage : "
                + etudiants.lister().size());

        RegleAdmission regle =
                e -> e.getNote() >= 10;

        Predicate<Etudiant> admission =
                regle::valider;

        List<String> admis =
                AnalyseEtudiants.nomsAdmis(
                        etudiants.lister(),
                        admission
                );

        System.out.println("Etudiants admis : " + admis);

        // =====================================
        // EXERCICE 2 : RECHERCHE GENERIQUE
        // =====================================

        System.out.println("\n===== EXERCICE 2 =====");

        // Question 2.2 : Rechercher l'étudiant ID 3

        Optional<Etudiant> resultatEtudiant =
                OutilsGeneriques.trouverPremier(
                        etudiants.lister(),
                        e -> e.getId() == 3
                );

        resultatEtudiant.ifPresentOrElse(
                e -> System.out.println(
                        "Etudiant trouvé : " + e.getNom()
                ),
                () -> System.out.println("Etudiant introuvable")
        );

        // Question 2.2 : Rechercher une filière commençant par R

        Optional<String> resultatFiliere =
                OutilsGeneriques.trouverPremier(
                        filieres.lister(),
                        f -> f.startsWith("R")
                );

        resultatFiliere.ifPresentOrElse(
                f -> System.out.println("Filière trouvée : " + f),
                () -> System.out.println("Filière introuvable")
        );

        // Question 2.3 : Rechercher ID 999 (absent)

        Optional<Etudiant> resultatAbsent =
                OutilsGeneriques.trouverPremier(
                        etudiants.lister(),
                        e -> e.getId() == 999
                );

        System.out.println("Recherche ID 999 : "
                + resultatAbsent);

        // Question 2.3 : Rechercher dans une liste vide

        List<Etudiant> listeVide = List.of();

        Optional<Etudiant> resultatVide =
                OutilsGeneriques.trouverPremier(
                        listeVide,
                        e -> e.getId() == 3
                );

        System.out.println("Recherche liste vide : "
                + resultatVide);

        // Question 2.4 : Types déduits
        System.out.println("\n===== QUESTION 2.4 =====");
        System.out.println("Premier appel : T = Etudiant");
        System.out.println("Retour : Optional<Etudiant>");

        System.out.println("Deuxième appel : T = String");
        System.out.println("Retour : Optional<String>");

        // Question 1.4 : ne compile pas
        // etudiants.ajouter("Informatique");



        // =====================================
        // EXERCICE 3 : COPIE GENERIQUE
        // =====================================

        // Question 3.1 : Préparer les données

        List<Integer> notesEntieres =
                List.of(12, 15, 18);

        List<Number> destination =
                new java.util.ArrayList<>();

        destination.add(12.5);

        // Question 3.2 : Copier les notes

        OutilsGeneriques.copier(
                notesEntieres,
                destination
        );

        // Question 3.3 : Vérifier les listes

        System.out.println("\n===== EXERCICE 3 =====");

        System.out.println(
                "Destination : " + destination
        );

        System.out.println(
                "Source : " + notesEntieres
        );

        // Question 3.4 : Analyse des types

        System.out.println("\n===== QUESTION 3.4 =====");

        System.out.println(
                "List<? extends T> : permet de lire les éléments"
        );

        System.out.println(
                "List<? super T> : permet d'ajouter des éléments"
        );

        // Ligne incorrecte : ne compile pas
        // OutilsGeneriques.copier(destination, notesEntieres);

        // Ligne incorrecte : ne compile pas
        // List<Number> nombres = notesEntieres;



    }
}
