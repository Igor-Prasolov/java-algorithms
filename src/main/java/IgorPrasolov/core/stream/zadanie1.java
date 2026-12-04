package IgorPrasolov.core.stream;

import java.util.ArrayList;
import java.util.List;

public class zadanie1 {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        for (int i = 1; i <= 20; i++) {
            list.add(i);
        }

        List<Integer> newList = list.stream()
                .filter(a -> a % 3 == 0)
                .map(a -> a * 2)
                .toList();

        System.out.println(newList);
    }
}
