package tp.lambdas;

import java.util.function.IntPredicate;
import java.util.function.IntUnaryOperator;

public class TypesPrimitifs {

    public static void main(String[] args) {

        IntPredicate estPositif = n -> n > 0;

        System.out.println("5 est positif ? "
                + estPositif.test(5));

        System.out.println("-3 est positif ? "
                + estPositif.test(-3));

        IntUnaryOperator incrementer = n -> n + 1;

        System.out.println("Incrément de 10 : "
                + incrementer.applyAsInt(10));
    }
}