package IgorPrasolov.Wengrow.array;

import java.util.Arrays;

public class BubbleSort {
    public static void bubbleSort(int[] arr) {
        int count = 0;
        int right = arr.length - 1;
        boolean flag = false;

        while (!flag) {
            flag = true;
            for (int i = 0; i < right; i++) {
                count++;
                if (arr[i] > arr[i + 1]) {
                    int temp = arr[i];
                    arr[i] = arr[i + 1];
                    arr[i + 1] = temp;
                    flag = false;
                }
            }
            right--;
        }
        System.out.println("Количество итераций " + count);
    }


    public static void main(String[] args) {
        int[] arr = {6, 3, 87, 6, 43 ,2 ,7 , 5 ,3, 6, 89, 7, 5 ,4};
        bubbleSort(arr);
        System.out.println(Arrays.toString(arr));
    }
}
