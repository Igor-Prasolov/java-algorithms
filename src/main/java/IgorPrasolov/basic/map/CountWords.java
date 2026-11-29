package IgorPrasolov.basic.map;

import java.util.HashMap;
import java.util.Map;

public class CountWords {

    static Map<String, Integer> countWords(String[] arr) {
        Map<String, Integer> map = new HashMap<>();
        for (String v : arr) {
            map.put(v, map.getOrDefault(v, 0) + 1);
        }

        return map;
    }

    public static void main(String[] args) {
        String[] words = {"java", "spring", "java", "sql", "spring", "java"};
        System.out.println(countWords(words));
    }
}
