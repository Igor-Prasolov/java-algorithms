package IgorPrasolov.Wengrow.array;

import java.util.Arrays;

public class One {
    public static void main(String[] args) {

        int[] arr = new int[100];
        int add = 1;
        for (int i = 0; i < arr.length; i++) {
            arr[i] = add;
            add++;
        }
        System.out.println(Arrays.toString(arr));
        System.out.println();

        int[] arr2 = new int[arr.length + 1];
        arr2[0] = 0;
        for (int i = 1; i < arr2.length; i++) {
            arr2[i] = arr[i - 1];
        }
        System.out.println(Arrays.toString(arr2));
    }
}

class One1 {
    public static void main(String[] args) {
        int[] arr = new int[100];
        int add = 1;
        for (int i = 0; i < arr.length; i++) {
            arr[i] = add;
            add++;
        }
        System.out.println(Arrays.toString(arr));
        System.out.println();

        int[] arr2 = new int[arr.length + 1];
        arr2[100] = 101;

        int length = 0;
        while (length < arr.length) {
            arr2[length] = arr[length];
            length++;
        }

        System.out.println(Arrays.toString(arr2));
    }
}

class One2 {
    public static void main(String[] args) {
        int[] arr = new int[100];
        int add = 1;
        for (int i = 0; i < arr.length; i++) {
            arr[i] = add;
            add++;
        }
        System.out.println(Arrays.toString(arr));
        System.out.println();


        int[] arr2 = new int[arr.length - 1];
        int length = 1;
        for (int i = 0; i < arr2.length; i++) {
            arr2[i] = arr[length];
            length++;
        }
        System.out.println(Arrays.toString(arr2));
    }
}

class One3 {
    public static void main(String[] args) {
        int[] arr = new int[100];
        int add = 1;
        for (int i = 0; i < arr.length; i++) {
            arr[i] = add;
            add++;
        }
        System.out.println(Arrays.toString(arr));
        System.out.println();

        int[] arr2 = new int[arr.length - 1];
        for (int i = 0; i < arr2.length; i++) {
            arr2[i] = arr[i];
        }
        System.out.println(Arrays.toString(arr2));
    }
}

class One4 {
    public static void main(String[] args) {
        String[] arr = {"apple", "banana", "orange", "apple", "asdg", "apple", "pineapple"};
        int count = 0;
        for (String a : arr) {
            if (a.equals("apple")) {
                count++;
            }
        }
        System.out.println(count);
    }
}
