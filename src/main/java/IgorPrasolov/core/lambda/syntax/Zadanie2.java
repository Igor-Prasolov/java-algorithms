package IgorPrasolov.core.lambda.syntax;

public class Zadanie2 {

    public static int execute(int a, int b, MathOperation operation) {
        return operation.calculate(a, b);
    }
    public static void main(String[] args) {
        MathOperation one = (x, y) -> x + y;
        MathOperation two = (x, y) -> x - y;
        MathOperation three = (x, y) -> x * y;

        System.out.println(execute(20, 5, one));
        System.out.println(execute(20, 5, two));
        System.out.println(execute(20, 5, three));
    }
}

interface MathOperation {
    int calculate(int a, int b);
}
