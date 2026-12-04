package IgorPrasolov.core.strings;

import java.util.Scanner;

public class RemoveDuplicateChars {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String s = scanner.nextLine().toLowerCase();
        char[] arr = s.toCharArray();
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < arr.length; i++) {
            int currentCountChar = 0;
            for (int j = 0; j < i; j++) {
                if (arr[j] == arr[i]) {
                    currentCountChar++;
                }
            }
            if (currentCountChar == 0) {
                sb.append(arr[i]);
            }
        }
        System.out.println(sb);
    }
}
