package IgorPrasolov.basic.map;

import java.util.HashMap;
import java.util.Map;

public class InvertMap {
    public static Map<Integer, String> map(Map<String, Integer> oldMap) {
        Map<Integer, String> newMap = new HashMap<>();
        for (Map.Entry<String, Integer> v : oldMap.entrySet()) {
            newMap.put(v.getValue(), v.getKey());
        }

        return newMap;
    }

    public static void main(String[] args) {
        Map<String, Integer> hashMap = new HashMap<>();
        hashMap.put("Ivan", 101);
        hashMap.put("Anna", 205);
        hashMap.put("Petr", 307);
        System.out.println(map(hashMap));
    }
}
