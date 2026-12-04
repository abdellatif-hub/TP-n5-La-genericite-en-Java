
package ma.emsi.gestion;

import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

public class OutilsGeneriques {

    // EXERCICE 2 : Recherche générique
    public static <T> Optional<T> trouverPremier(
            List<T> elements,
            Predicate<T> condition) {

        for (T element : elements) {
            if (condition.test(element)) {
                return Optional.of(element);
            }
        }

        return Optional.empty();
    }

    // EXERCICE 3 : Copie générique entre deux listes
    public static <T> void copier(
            List<? extends T> source,
            List<? super T> destination) {

        for (T element : source) {
            destination.add(element);
        }
    }
}
