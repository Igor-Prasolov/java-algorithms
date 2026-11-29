package IgorPrasolov.basic.map;

import java.util.HashMap;
import java.util.Map;

public class FindNameById {
    static String findNameById(String[] names, int[] ids, int searchNameById) {
        Map<Integer, String> map = new HashMap<>();
        int index = 0;
        for (String v : names) {
            map.put(ids[index], v);
            index++;
        }

        return map.get(searchNameById);
    }

    public static void main(String[] args) {
        String[] names = {"Ivan", "Anna", "Petr"};
        int[] ids = {101, 205, 307};
        System.out.println(findNameById(names, ids, 205));
    }
}
