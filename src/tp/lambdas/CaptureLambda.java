package tp.lambdas;

import java.util.function.IntUnaryOperator;

public class CaptureLambda {

    public static void main(String[] args) {

        int multiplicateur = 5;

        IntUnaryOperator multiplier =
                n -> n * multiplicateur;

        System.out.println("10 * 5 = "
                + multiplier.applyAsInt(10));
    }
}