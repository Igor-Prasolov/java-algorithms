package IgorPrasolov.Wengrow.array;

import java.util.Arrays;

public class SelectionSort {
    public static void selectionSort(int[] arr) {
        int left = 0;
        int count = 0;
        int index = 0;

        while (left < arr.length) {
            int min = arr[left];
            for (int i = left; i < arr.length; i++) {
                count++;
                if (min >= arr[i]) {
                    index = i;
                    min = arr[index];
                }
            }
            int temp = arr[left];
            arr[left] = min;
            arr[index] = temp;

            left++;
        }
        System.out.println(Arrays.toString(arr) + "\nКоличество итераций " + count);
    }


    public static void main(String[] args) {
        int[] arr = {6, 8, 33, 6, 2, 1};
        selectionSort(arr);

    }
}
