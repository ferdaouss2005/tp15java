package tp.lambdas;

import java.util.function.Predicate;
import java.util.function.Function;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class InterfacesStandard {

    public static void main(String[] args) {

        Predicate<Integer> estPair =
                n -> n % 2 == 0;

        System.out.println("4 est pair ? "
                + estPair.test(4));

        Function<Integer, Integer> doubler =
                n -> n * 2;

        System.out.println("Double de 5 : "
                + doubler.apply(5));

        Consumer<String> afficher =
                msg -> System.out.println("Message : " + msg);

        afficher.accept("Bonjour");

        Supplier<String> fournir =
                () -> "Bienvenue en Java";

        System.out.println(fournir.get());
    }
}