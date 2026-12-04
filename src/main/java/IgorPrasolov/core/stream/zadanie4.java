package IgorPrasolov.core.stream;

import java.util.List;

public class zadanie4 {
    public static void main(String[] args) {
        List<String> names = List.of("Java", "Spring", "Java", "Docker", "SQL", "Spring", "Hibernate");

        List<String> newList = names.stream()
                .filter(s -> s.length() > 3)
                .map(String::toUpperCase)
                .distinct()
                .sorted()
                .toList();

        System.out.println(newList);
    }
}
