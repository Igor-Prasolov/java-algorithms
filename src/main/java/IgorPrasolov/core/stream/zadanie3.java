package IgorPrasolov.core.stream;

import java.util.List;

public class zadanie3 {
    public static void main(String[] args) {
        List<String> names = List.of("alex", "anna", "boris", "andrey", "maria");

        names.stream()
                .filter(s -> s.startsWith("a"))
                .map(String::toUpperCase)
                .forEach(s -> {
                    System.out.println(s);
                });


    }
}
