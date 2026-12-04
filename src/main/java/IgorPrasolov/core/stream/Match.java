package IgorPrasolov.core.stream;

import java.util.List;

public class Match {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(2, 4, 6, 8, 10, 15);

//        anyMatch() — возвращает true, если хотя бы один элемент удовлетворяет условию.
//        allMatch() — возвращает true, если все элементы удовлетворяют условию.
//        noneMatch() — возвращает true, если ни один элемент не удовлетворяет условию.
        boolean bool = numbers.stream()
                .anyMatch(x -> x > 12);

        boolean bool2 = numbers.stream()
                .allMatch(x -> x % 2 == 0);

        boolean bool3 = numbers.stream()
                .noneMatch(x -> x < 0);

        System.out.println(bool + "\n" + bool2 + "\n" + bool3);
    }
}
