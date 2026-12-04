package IgorPrasolov.core.lambda.interfaces;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

public class zadanie3 {
    public static List<String> processNumbers(List<Integer> numbers, Predicate<Integer> predicate,
                                              Function<Integer, String> function) {
        List<String> newList = new ArrayList<>();
        for (Integer n : numbers) {
            if (predicate.test(n)) {
                newList.add(function.apply(n));
            }
        }
        return newList;
    }

    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        for (int i = 1; i < 11; i++) {
            list.add(i);
        }

        Predicate<Integer> pred = x -> x % 2 == 0;
        Function<Integer, String> func = x -> "Число: " + x;

        System.out.println(processNumbers(list, pred, func));
    }
}
