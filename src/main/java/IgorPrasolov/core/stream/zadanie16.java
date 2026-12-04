package IgorPrasolov.core.stream;

import java.util.List;

public class zadanie16 {
    public static void main(String[] args) {
        List<List<String>> words = List.of(List.of("Java", "SQL", "Spring"),
                List.of("Docker", "Java"), List.of("Hibernate", "SQL", "Spring"));

        List<String> strings = words.stream()
                .flatMap(List::stream)
                .filter(s -> s.length() > 4)
                .distinct()
                .sorted()
                .toList();

        System.out.println(strings);
    }
}
