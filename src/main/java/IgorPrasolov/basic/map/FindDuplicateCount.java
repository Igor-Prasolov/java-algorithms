package IgorPrasolov.basic.map;

import java.util.HashMap;
import java.util.Map;

public class FindDuplicateCount {
    public static Map<Integer, Integer> findDuplicateCount(int[] arr) {
        Map<Integer, Integer> map = new HashMap<>();

        for (Integer v : arr) {
            map.put(v, map.getOrDefault(v, 0) + 1);
        }
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (entry.getValue() > 1) {
                System.out.println(entry.getKey() + " : " + entry.getValue());
            }
        }


        return map;
    }

    public static void main(String[] args) {
        int[] arr = {4, 2, 7, 2, 4, 2, 9, 9};
        System.out.println(findDuplicateCount(arr));
    }
}
