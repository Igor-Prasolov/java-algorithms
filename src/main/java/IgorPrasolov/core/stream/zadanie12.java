package IgorPrasolov.core.stream;

import java.util.List;

public class zadanie12 {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(12, 25, 7, 40, 31, 18, 45);

        int num1 = numbers.stream()
                .filter(x -> x > 20)
                .findFirst().orElse(-1);

        int num2 = numbers.parallelStream()
                .filter(x -> x > 20)
                .findAny().orElse(-1);

        System.out.println(num1);
        System.out.println(num2);
    }
}
