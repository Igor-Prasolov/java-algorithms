package IgorPrasolov.yandexContext.easy;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayDeque;
import java.util.Deque;

public class ValidBracketSequence8 {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        char[] arr = reader.readLine().toCharArray();
        Deque<Character> deque = new ArrayDeque<>();


        for (Character c : arr) {
            if (c == '(' || c == '[' || c == '{') {
                deque.push(c);
            }

            if (c == ')' || c == ']' || c == '}') {
                if (deque.isEmpty()) {
                    System.out.println("no");
                    return;
                }
            }

            switch (c) {
                case ')' -> {
                    if (deque.peek() == '(') {
                        deque.pop();
                        break;
                    }
                    System.out.println("no");
                    return;
                }
                case '}' -> {
                    if (deque.peek() == '{') {
                        deque.pop();
                        break;
                    }
                    System.out.println("no");
                    return;
                }
                case ']' -> {
                    if (deque.peek() == '[') {
                        deque.pop();
                        break;
                    }
                    System.out.println("no");
                    return;
                }
            }
        }

        if (deque.isEmpty()) {
            System.out.println("yes");
            return;
        }
        System.out.println("no");

        /*
        Пример ввода и вывода числа n, где -10^9 < n < 10^9:
        int n = Integer.parseInt(reader.readLine());
        writer.write(String.valueOf(n));
        */

        reader.close();
        writer.close();
    }
}



