package tp.lambdas;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class Validation {

    public static void main(String[] args) {

        List<Predicate<String>> regles =
                new ArrayList<>();

        regles.add(email -> email.contains("@"));

        regles.add(email -> email.length() > 5);

        regles.add(email -> !email.startsWith("-"));

        String email = "user@example.com";

        boolean valide = regles.stream()
                .allMatch(regle -> regle.test(email));

        System.out.println("Email valide ? " + valide);

        String emailInvalide = "-bad";

        boolean invalide = regles.stream()
                .allMatch(regle -> regle.test(emailInvalide));

        System.out.println("Email invalide ? " + invalide);
    }
}