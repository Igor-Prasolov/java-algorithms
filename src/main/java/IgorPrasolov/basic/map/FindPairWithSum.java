package IgorPrasolov.basic.map;

import java.util.HashSet;
import java.util.Set;

public class FindPairWithSum {
    public static boolean hasPairWithSum(int[] arr, int target) {
        Set<Integer> set = new HashSet<>();

        for (int v : arr) {
            int targ = target - v;
            if (set.contains(targ)) {
                return true;
            }
            set.add(v);
        }

        return false;
    }

    public static void main(String[] args) {
        int[] arr = {3, 7, 1, 9};
        System.out.println(hasPairWithSum(arr, 10));
    }
}
