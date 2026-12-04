package IgorPrasolov.core.stream;

import java.util.List;

public class zadanie5 {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(15, 3, 9, 21, 6, 12, 18, 3, 9, 24);
        List<Integer> newList = numbers.stream()
                .distinct()
                .sorted()
                .skip(2)
                .limit(4)
                .toList();
        System.out.println(newList);
    }
}
