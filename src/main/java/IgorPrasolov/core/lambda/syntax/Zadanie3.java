package IgorPrasolov.core.lambda.syntax;

public class Zadanie3 {



    public static void main(String[] args) {
        NumberProcessor one = x -> {
            int sum = (x * 2) + 10;
            return sum;
        };

        NumberProcessor two = x -> {
            if (x < 0) {
                return 0;
            }
            return x;
        };

        System.out.println(one.process(5));
        System.out.println(two.process(-7));
        System.out.println(two.process(12));
    }
}

interface NumberProcessor {
    int process(int number);
}
