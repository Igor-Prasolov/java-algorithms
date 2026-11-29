package IgorPrasolov.basic.map;

import java.util.LinkedHashMap;
import java.util.Map;

public class FirstUniqueNumber {
    static int firstUniqueNumber(int[] arr) {
        Map<Integer, Integer> linkedMap = new LinkedHashMap<>();
        for (int v : arr) {
            linkedMap.put(v, linkedMap.getOrDefault(v, 0) + 1);
        }

        for (Map.Entry<Integer, Integer> v : linkedMap.entrySet()) {
            if (v.getValue() == 1) {
                return v.getKey();
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {4, 5, 8, 2, 4, 5, 8};
        System.out.println(firstUniqueNumber(arr));
    }
}
