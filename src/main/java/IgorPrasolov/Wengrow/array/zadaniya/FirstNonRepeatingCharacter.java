package IgorPrasolov.Wengrow.array.zadaniya;

import java.util.LinkedHashMap;
import java.util.Map;

public class FirstNonRepeatingCharacter {
    public static void firstNonRepeatingCharacter(String s) {
        int count = 0;
        LinkedHashMap<Character, Integer> map = new LinkedHashMap<>();

        for (char v : s.toCharArray()) {
            map.put(v, map.getOrDefault(v, count) + 1);
        }

        System.out.println(map);
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            if (entry.getValue() == 1) {
                System.out.println(entry.getKey());
                return;
            }
        }

        
    }

    public static void main(String[] args) {
        String s = "minimum";
        firstNonRepeatingCharacter(s);
    }
}
