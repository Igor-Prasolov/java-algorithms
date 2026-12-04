package IgorPrasolov.core.stream;

import java.util.List;

public class zadanie8 {
    public static void main(String[] args) {
        List<String> technologies = List.of("Java", "Spring", "Java", "Hibernate", "SQL", "Docker", "Spring", "JPA");

        Long l = technologies.stream().filter(s -> s.length() > 4)
                .distinct()
                .count();

        System.out.println(l);
    }
}
