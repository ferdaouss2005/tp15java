package tp.lambdas;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.function.Function;

public class ExceptionsLambda {

    public static void main(String[] args) {

        Function<Path, String> lireFichier = path -> {

            try {
                return Files.readString(path);

            } catch (IOException e) {
                return "Erreur : " + e.getMessage();
            }
        };

        String resultat = lireFichier.apply(
                Path.of("fichier_inexistant.txt")
        );

        System.out.println(resultat);
    }
}