package tp.lambdas;

import java.util.function.Function;
import java.util.function.BiFunction;

public class SyntaxeLambda {

    public static void main(String[] args) {

        Function<Integer, Integer> carre =
                n -> n * n;

        System.out.println("Carré de 4 : "
                + carre.apply(4));

        BiFunction<Integer, Integer, Integer> somme =
                (a, b) -> a + b;

        System.out.println("Somme de 2 et 3 : "
                + somme.apply(2, 3));

        Function<Integer, String> description = n -> {
            String res = "Valeur : " + n;
            return res;
        };

        System.out.println(description.apply(10));
    }
}