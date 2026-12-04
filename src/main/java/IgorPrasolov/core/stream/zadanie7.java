package IgorPrasolov.core.stream;

import java.util.Comparator;
import java.util.List;

public class zadanie7 {
    public static void main(String[] args) {
        List<String> list = List.of("Java", "PostgreSQL", "SQL", "Docker", "Spring", "JPA", "Hibernate");
        List<String> newList = list.stream()
                .filter(s -> s.length() > 3)
                .sorted(Comparator.comparingInt(String::length).reversed())
                .limit(3)
                .toList();

        System.out.println(newList);
    }
}
