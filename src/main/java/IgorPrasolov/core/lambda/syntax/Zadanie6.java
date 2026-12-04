package IgorPrasolov.core.lambda.syntax;

public class Zadanie6 {

    public static NumberProcessor createMultiplier(int multiplier) {
        return x -> multiplier * x;
    }

    public static void main(String[] args) {
        NumberProcessor multiplyByThree = createMultiplier(3);
        NumberProcessor multiplyByTen = createMultiplier(10);

        System.out.println(multiplyByTen.process(5));
        System.out.println(multiplyByThree.process(5));

    }
}
