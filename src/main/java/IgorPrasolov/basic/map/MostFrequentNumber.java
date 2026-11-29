package IgorPrasolov.basic.map;

import java.util.HashMap;
import java.util.Map;

public class MostFrequentNumber {
    public static void mostFrequentNumber(int[] arr) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int v : arr) {
            map.put(v, map.getOrDefault(v, 0) + 1);
        }
        int count = 0;
        int num = 0;
        for (Map.Entry<Integer, Integer> v : map.entrySet()) {
            if (v.getValue() > count) {
                count = v.getValue();
                num = v.getKey();
            }
        }

        System.out.println("Число " + num + " встерчается " + count + " раз");
    }

    public static void main(String[] args) {
        int[] arr = {4, 2, 7, 2, 4, 2, 9};
        mostFrequentNumber(arr);
    }
}
