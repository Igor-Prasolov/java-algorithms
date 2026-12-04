package IgorPrasolov.core.lambda.syntax;

public class zadanie4 {
    public static void main(String[] args) {
        int multiplier = 3;

        NumberProcessor one = x -> x * multiplier;

        System.out.println(one.process(5));
        System.out.println(one.process(10));

    }

}

