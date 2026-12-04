package IgorPrasolov.core.lambda.interfaces;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class Funct {
    public static List<String> convertNumbers(List<Integer> list, Function<Integer, String> function) {
        List<String> newList = new ArrayList<>();
        for (Integer v : list) {
            String res = function.apply(v);
            newList.add(res);
        }

        return newList;
    }

    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        for (int i = 1; i <= 5; i++) {
            list.add(i);
        }

        Function<Integer, String> one = x -> "Число: " + x;
        Function<Integer, String> two = x -> {
            if (x % 2 == 0) {
                return "Четное";
            } else {
                return "Нечетное";
            }
        };

        System.out.println(convertNumbers(list, one));
        System.out.println(convertNumbers(list, two));
    }
}
