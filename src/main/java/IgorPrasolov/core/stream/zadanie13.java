package IgorPrasolov.core.stream;

import java.util.Comparator;
import java.util.List;

public class zadanie13 {
    public static void main(String[] args) {
        List<String> technologies = List.of("Java", "Spring", "Hibernate", "SQL", "Docker");

        String first = technologies.stream()
                .max(Comparator.comparingInt(String::length)).orElse("Unknown");

        String second = technologies.stream()
                .min(Comparator.comparingInt(String::length)).orElse("Unknown");

        System.out.println(first);
        System.out.println(second);
    }
}
