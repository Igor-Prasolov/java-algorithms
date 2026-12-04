package IgorPrasolov.core.stream;

import java.util.List;

public class zadanie11 {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(3, 7, 12, 5, 18, 9, 21);

        int num = numbers.stream()
                .filter(x -> x > 10)
                .findFirst().orElse(-1);

        int num2 = numbers.stream()
                .filter(x -> x > 100)
                .findFirst().orElse(-1);

        System.out.println(num);
        System.out.println(num2);
    }
}
