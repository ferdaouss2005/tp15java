package tp.lambdas;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.LongStream;
import java.util.stream.Stream;

public class ComptageTodo {

    public static long compterTodo(Path fichier) {

        try (Stream<String> lignes = Files.lines(fichier)) {

            return lignes
                    .filter(ligne -> ligne.contains("TODO"))
                    .count();

        } catch (IOException e) {
            return 0;
        }
    }

    public static void main(String[] args) {

        try (Stream<Path> fichiers = Files.walk(Path.of("src"))) {

            long totalTodo = fichiers
                    .filter(p -> p.toString().endsWith(".java"))
                    .flatMapToLong(p ->
                            LongStream.of(compterTodo(p)))
                    .sum();

            System.out.println("Total de TODO : " + totalTodo);

        } catch (IOException e) {

            System.err.println("Erreur : " + e.getMessage());
        }
    }
}