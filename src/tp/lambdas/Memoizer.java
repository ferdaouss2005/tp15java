package tp.lambdas;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.stream.IntStream;

public class Memoizer {

    public static <K, V> Function<K, V> memoize(
            Function<K, V> fonction) {

        Map<K, V> cache = new ConcurrentHashMap<>();

        return key -> cache.computeIfAbsent(key, fonction);
    }

    public static void main(String[] args) {

        Function<Integer, Long> factorielle = n -> {

            System.out.println("Calcul de " + n + "!");

            return IntStream.rangeClosed(1, n)
                    .asLongStream()
                    .reduce(1L, (a, b) -> a * b);
        };

        Function<Integer, Long> factorielleMemo =
                memoize(factorielle);

        System.out.println(factorielleMemo.apply(5));

        System.out.println(factorielleMemo.apply(5));
    }
}
