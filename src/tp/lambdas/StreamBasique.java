package tp.lambdas;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamBasique {

    public static void main(String[] args) {

        List<Integer> nombres =
                Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        List<Integer> resultat = nombres.stream()
                .filter(n -> n % 2 == 0)
                .map(n -> n * 2)
                .collect(Collectors.toList());

        System.out.println("Résultat : " + resultat);
    }
}