package IgorPrasolov.basic.map;

import java.util.*;

public class GroupByFirstLetter {

    public static Map<Character, List<String>> map(String[] strings) {
        Map<Character, List<String>> map = new HashMap<>();
      for (String v : strings) {
          char key = v.charAt(0);

          if (!map.containsKey(key)) {
              map.put(key, new ArrayList<>());
          }
          map.get(key).add(v);
      }
        return map;
    }

    public static void main(String[] args) {
        String[] strings = {"java", "spring", "sql", "json", "stream", "docker"};

        System.out.println(map(strings));
    }
}
