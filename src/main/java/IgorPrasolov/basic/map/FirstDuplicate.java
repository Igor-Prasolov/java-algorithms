package IgorPrasolov.basic.map;

import java.util.HashSet;
import java.util.Set;

public class FirstDuplicate {

    static int firstDuplicate(int[] arr) {
        Set<Integer> set = new HashSet<>();
        for (int v : arr) {
            if (!set.add(v)) {
                return v;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {3, 5, 1, 4, 5, 2, 3};
        System.out.println(firstDuplicate(arr));
    }
}
