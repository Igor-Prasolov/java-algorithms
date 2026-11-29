package IgorPrasolov.Wengrow.array;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class isSubset {
    public static boolean isSubset(String[] arr1, String[] arr2) {
        String[] large;
        String[] small;

        if (arr1.length > arr2.length) {
            large = arr1;
            small = arr2;
        } else {
            large = arr2;
            small = arr1;
        }

        Set<String> set = new HashSet<>(Arrays.asList(large));

        for (String v : small) {
            if (!set.contains(v)) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        String[] arrFirst = {"a", "b", "c", "d", "f", "j"};
        String[] arrSecond = {"a", "b", "f"};

        System.out.println(isSubset(arrFirst, arrSecond));
    }
}
