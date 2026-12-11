package tp.lambdas;

public class ConceptLambda {
    public static void main(String[] args) {

        Runnable message = () ->
            System.out.println("Bonjour avec une lambda !");

        message.run();
    }
}