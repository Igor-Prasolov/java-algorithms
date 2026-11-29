package IgorPrasolov.Wengrow.array;


import java.util.HashSet;
import java.util.Set;

public class HasDuplicate {
    public static boolean hasDuplicateSet(int[] arr) {
        int count = 0;
        Set<Integer> set = new HashSet<>();
        for (int v : arr) {
            count++;
            if (!set.add(v)) {
                System.out.println("Количество итераций " + count);
                return true;
            }
        }
        System.out.println("Количество итераций " + count);
        return false;
    }

    public static boolean hasDuplicateTwo(int[] arr) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length; j++) {
                count++;
                if (i != j && arr[j] == arr[i]) {
                    System.out.println("Количество итераций " + count);
                    return true;
                }
            }
        }
        System.out.println("Количество итераций " + count);
        return false;
    }

    public static boolean hasDuplicateNewArr(int[] arr) {
        int max = arr[0];
        int count = 0;
        for (int v : arr) {
            count++;
            if (max < v) {
                max = v;
            }
        }

        int[] newArr = new int[max + 1];
        for (int i = 0; i < arr.length; i++) {
            count++;
            if (newArr[arr[i]] == 1) {
                System.out.println("Количество итераций " + count);
                return true;
            }
            newArr[arr[i]] = 1;
        }
        System.out.println("Количество итераций " + count);
        return false;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 8};
        System.out.println(hasDuplicateSet(arr));
        System.out.println();
        System.out.println(hasDuplicateTwo(arr));
        System.out.println();
        System.out.println(hasDuplicateNewArr(arr));
    }
}
