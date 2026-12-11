package tp.lambdas;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StreamAvance {

    public static void main(String[] args) {

        List<String> mots =
                Arrays.asList("java", "python", "java",
                        "c", "python", "java");

        Map<String, Long> comptage = mots.stream()
                .collect(Collectors.groupingBy(
                        m -> m,
                        Collectors.counting()
                ));

        System.out.println("Comptage : " + comptage);

        int sommeLongueurs = mots.stream()
                .mapToInt(String::length)
                .sum();

        System.out.println("Somme des longueurs : "
                + sommeLongueurs);
    }
}