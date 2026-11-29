package IgorPrasolov.Wengrow.array.zadaniya;

import java.util.HashSet;
import java.util.Set;

public class Intersection {
    public static Set<Integer> intersection(int[] arr1, int[] arr2) {
        int[] large;
        int[] small;

        if (arr1.length > arr2.length) {
            large = arr1;
            small = arr2;
        } else if (arr1.length == arr2.length){
            large = arr1;
            small = arr2;
        } else {
            large = arr2;
            small = arr1;
        }
        Set<Integer> set = new HashSet<>();
        for (int v : small) {
            set.add(v);
        }
        Set<Integer> saved = new HashSet<>();
        for (int v : large) {
            if (set.contains(v)) {
                saved.add(v);
            }
        }

        return saved;
    }

    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3, 4, 5};
        int[] arr2 = {0, 2, 4, 6, 8};

        System.out.println(intersection(arr1, arr2));
    }
}
