package IgorPrasolov.basic.arrays;


import java.util.Arrays;

public class RemoveDuplicatesFromSortedArray {
    public static void main(String[] args) {
        int[] arr = {1, 1, 2, 2, 2, 3, 4, 4, 5, 6, 6};
        int unique = 1;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] != arr[i - 1]) {
                unique++;
            }
        }
        System.out.println(unique);

        int[] uniqueArr = new int[unique];
        int read = 1;
        int write = 1;
        uniqueArr[0] = arr[0];
        while (read < arr.length) {
            if (arr[read] != arr[read - 1]) {
                uniqueArr[write] = arr[read];
                write++;
            }
            read++;
        }
        System.out.println(Arrays.toString(uniqueArr));
    }
}

