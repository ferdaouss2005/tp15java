package tp.lambdas;

public class TestLambda {

    public static void main(String[] args) {

        Calculateur addition = (a, b) -> a + b;

        Calculateur multiplication = (a, b) -> a * b;

        System.out.println("Addition : "
                + addition.calculer(5, 3));

        System.out.println("Multiplication : "
                + multiplication.calculer(5, 3));
    }
}