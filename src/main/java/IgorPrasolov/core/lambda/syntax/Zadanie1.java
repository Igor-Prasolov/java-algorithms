package IgorPrasolov.core.lambda.syntax;


public class Zadanie1 {
    public static void main(String[] args) {
        StringChecker l = x -> x.length() > 5;
        StringChecker sw = x -> x.startsWith("A");

        System.out.println(l.check("Apple"));
        System.out.println(sw.check("Apple"));

        System.out.println(l.check("abc"));
        System.out.println(sw.check("abc"));
    }
}

interface StringChecker {
    boolean check(String value);
}
