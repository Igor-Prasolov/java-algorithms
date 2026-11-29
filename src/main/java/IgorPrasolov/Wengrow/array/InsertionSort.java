package IgorPrasolov.Wengrow.array;

import java.util.Arrays;

public class InsertionSort {
    public static void insertionSort(int[] arr) {
        for (int index = 1; index < arr.length; index++) {
            int tempValue = arr[index];
            int position = index - 1;

            while (position >= 0) {
                if (arr[position] > tempValue) {
                    arr[position + 1] = arr[position];
                    position--;
                } else {
                    break;
                }
            }

            arr[position + 1] = tempValue;
        }

    }

    public static void main(String[] args) {
        int[] arr = {5, 7, 4, 9, 11, 1};
        insertionSort(arr);
        System.out.println(Arrays.toString(arr));
    }
}
