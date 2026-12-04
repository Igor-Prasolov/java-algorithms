package IgorPrasolov.core.stream;

import java.util.Comparator;
import java.util.List;

public class zadanie6 {
    public static void main(String[] args) {

        List<Integer> numbers = List.of(12, 5, 20, 8, 20, 3, 15, 12, 7);
        List<Integer> newList = numbers.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .limit(3)
                .toList();
        System.out.println(newList);

    }
}
