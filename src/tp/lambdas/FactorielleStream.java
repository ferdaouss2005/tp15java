package tp.lambdas;

import java.util.stream.IntStream;

public class FactorielleStream {

    public static void main(String[] args) {

        int n = 5;

        long factorielle = IntStream.rangeClosed(1, n)
                .asLongStream()
                .reduce(1L, (a, b) -> a * b);

        System.out.println(n + "! = " + factorielle);
    }
}