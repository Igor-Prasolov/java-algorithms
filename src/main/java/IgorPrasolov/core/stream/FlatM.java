package IgorPrasolov.core.stream;

import java.util.List;

public class FlatM {
    public static void main(String[] args) {
        List<List<Integer>> numbers = List.of(List.of(1, 2, 3), List.of(4, 5), List.of(6, 7, 8));

        List<Integer> newList = numbers.stream()
                .flatMap(num -> num.stream()
                        .filter(x -> x % 2 == 0)
                        .map(x -> x * 10))
                .toList();

        System.out.println(newList);
    }
}
