package IgorPrasolov.core.lambda.interfaces;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class Pred {

    public static List<Integer> filterNumbers(List<Integer> list, Predicate<Integer> predicate) {
        List<Integer> newList = new ArrayList<>();
        for (Integer v : list) {
            if (predicate.test(v)) {
                newList.add(v);
            }
        }
        return newList;
    }

    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        for (int i = 1; i <= 10; i++) {
            list.add(i);
        }

        Predicate<Integer> one = x -> x % 2 == 0;
        Predicate<Integer> two = x -> x > 5;

        System.out.println(filterNumbers(list, one));
        System.out.println(filterNumbers(list, two));
    }
}
