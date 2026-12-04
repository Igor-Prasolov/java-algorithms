package IgorPrasolov.core.lambda.interfaces;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

public class zadanie4 {
    public static List<Integer> processStrings(List<String> strings, Predicate<String> predicate,
                                               Function<String, Integer> function) {
        List<Integer> newList = new ArrayList<>();
        for (String v : strings) {
            if (predicate.test(v)) {
                newList.add(function.apply(v));
            }
        }
        return newList;
    }

    public static void main(String[] args) {
        List<String> list = List.of("Java", "Spring", "SQL", "Hibernate", "Docker", "API");

        Predicate<String> pred = x -> x.length() > 4;
        Function<String, Integer> func = x -> x.length();

        System.out.println(processStrings(list, pred, func));

        Predicate<String> pred2 = x -> x.contains("a");
        Function<String, Integer> fucn2 = x -> x.indexOf("a");

        System.out.println(processStrings(list, pred2, fucn2));
    }
}
