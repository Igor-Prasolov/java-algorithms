package IgorPrasolov.Wengrow.array;


import java.util.Arrays;

class BinarySearch {
    public static Integer binarySearch(int[] array, int searchValue) {
        int count = 0;
        int left = 0;
        int right = array.length - 1;

        while (left <= right) {
            count++;
            int mid = (left + right) / 2;
            int midValue = array[mid];
            if (searchValue == midValue) {
                System.out.println("Количество итераций " + count);
                return searchValue;
            }
            if (searchValue < midValue) {
                right = mid - 1;
            }
            if (searchValue > midValue) {
                left = mid + 1;
            }
        }
        System.out.println("Количество итераций " + count);
        return -1;

    }


    public static void main(String[] args) {
        int[] arr = new int[5];
        int num = 1;
        for (int i = 0; i < arr.length; i++) {
            arr[i] = num;
            num++;
        }
        System.out.println(Arrays.toString(arr));

        System.out.println(binarySearch(arr, 1));
    }
}