package IgorPrasolov.yandexContext.easy;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class PalindromeCheck289 {
    
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        char[] chars = reader.readLine().toLowerCase().trim().toCharArray();
        int right = chars.length - 1;
        int left = 0;

        while (left <= right) {
            if (chars[left] == ' ') {
                left++;
                continue;
            }
            if (chars[right] == ' ') {
                right--;
                continue;
            }
            if (chars[left] != chars[right]) {
                System.out.println("It is not a palindrome");
                return;
            }
            left++;
            right--;
        }
        System.out.println("It is a palindrome");

        /*
        Пример ввода и вывода числа n, где -10^9 < n < 10^9:
        int n = Integer.parseInt(reader.readLine());
        writer.write(String.valueOf(n));
        */

        reader.close();
        writer.close();
    }
}

