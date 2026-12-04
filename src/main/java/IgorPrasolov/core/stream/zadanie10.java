package IgorPrasolov.core.stream;

import java.util.List;

public class zadanie10 {
    public static void main(String[] args) {
        List<String> technologies = List.of(
                "Java", "java", "Spring", "SQL",
                "Docker", "spring", "Hibernate", "API", "Kotlin"
        );

        List<String> newList = technologies.stream()
                .map(String::toLowerCase)
                .filter(s -> s.length() > 3)
                .distinct()
                .sorted()
                .skip(1)
                .limit(3)
                .toList();

        System.out.println(newList);
    }

}
