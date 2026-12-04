package IgorPrasolov.core.lambda.interfaces;

import java.util.List;
import java.util.function.Consumer;

public class Cons {

    public static void main(String[] args) {
        List<String> list = List.of("Abc", "Bvsd", "Cbd");

        Consumer<String> consumer = x -> System.out.println(x.toUpperCase());

        consumer.accept("Java");
        list.forEach(consumer);
    }
}
