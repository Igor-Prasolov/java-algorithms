package IgorPrasolov.core.stream;

import java.util.ArrayList;
import java.util.List;

public class zadanie2 {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        for (int i = 1; i <= 15; i++) {
            list.add(i);
        }

        int sum = list.stream()
                .filter(x -> x % 2 != 0)
                .map(x -> x * x)
                .reduce(0, (a, b) -> a + b);

        System.out.println(sum);
    }
}
