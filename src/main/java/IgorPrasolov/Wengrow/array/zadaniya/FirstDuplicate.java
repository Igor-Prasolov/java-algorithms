package IgorPrasolov.Wengrow.array.zadaniya;

import java.util.HashSet;
import java.util.Set;

public class FirstDuplicate {
    public static String firstDuplicate(String[] arr) {
        Set<String> set = new HashSet<>();
        for (String v : arr) {
            if (!set.add(v)) {
                return v;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        String[] arr = {"a", "b", "c", "d", "c", "e", "f"};
        System.out.println(firstDuplicate(arr));
    }
}
