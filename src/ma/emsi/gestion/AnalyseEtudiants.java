package ma.emsi.gestion;

import java.util.List;
import java.util.function.Predicate;

public class AnalyseEtudiants {

    public static List<String> nomsAdmis(
            List<Etudiant> etudiants,
            Predicate<Etudiant> condition
    ) {

        return etudiants.stream()
                .filter(condition)
                .map(Etudiant::getNom)
                .toList();
    }
}