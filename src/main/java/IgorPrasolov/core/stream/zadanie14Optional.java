package IgorPrasolov.core.stream;

import java.util.List;
import java.util.Optional;

public class zadanie14Optional {
    public static void main(String[] args) {
        List<String> technologies = List.of("Java", "SQL", "Spring", "Docker");

        Optional<String> first = technologies.stream()
                .filter(s -> s.startsWith("S"))
                .findFirst();


        Optional<String> second = technologies.stream()
                .filter(s -> s.startsWith("P"))
                .findFirst();

        System.out.println(first.map(String::toUpperCase).orElse("NOT FOUND"));
        System.out.println(second.map(String::toUpperCase).orElse("NOT FOUND"));
    }
}
