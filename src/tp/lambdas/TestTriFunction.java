package tp.lambdas;

public class TestTriFunction {

    public static void main(String[] args) {

        TriFunction<Integer, Integer, Integer, Integer> somme =
                (a, b, c) -> a + b + c;

        TriFunction<Integer, Integer, Integer, Integer> sommeDoublee =
                somme.andThen(n -> n * 2);

        System.out.println("Somme : "
                + somme.apply(1, 2, 3));

        System.out.println("Somme doublée : "
                + sommeDoublee.apply(1, 2, 3));
    }
}