package IgorPrasolov.Wengrow.array;

import java.util.Arrays;

public class MergeSort {
    public static int[] mergeSorted(int[] arr) {

        if (arr.length <= 1) {
            return arr;
        }

        int leftArr[] = Arrays.copyOfRange(arr, 0, arr.length / 2);
        int rightArr[] = Arrays.copyOfRange(arr, arr.length / 2, arr.length);
        int[] result = new int[arr.length];
        int leftInx = 0;
        int rightIdx = 0;
        int resultIdx = 0;

        leftArr = mergeSorted(leftArr);
        rightArr = mergeSorted(rightArr);

        while (leftInx < leftArr.length && rightIdx < rightArr.length) {
            if (leftArr[leftInx] <= rightArr[rightIdx]) {
                result[resultIdx] = leftArr[leftInx];
                leftInx++;
                resultIdx++;

            } else {
                result[resultIdx] = rightArr[rightIdx];
                rightIdx++;
                resultIdx++;
            }
        }

        while (leftInx < leftArr.length) {
            result[resultIdx] = leftArr[leftInx];
            resultIdx++;
            leftInx++;
        }

        while (rightIdx < rightArr.length) {
            result[resultIdx] = rightArr[rightIdx];
            resultIdx++;
            rightIdx++;
        }

        return result;
    }

    public static void main(String[] args) {
        int[] arr = {8, 7, 4, 3, 5, 9};
        System.out.println(Arrays.toString(mergeSorted(arr)));
    }

}
