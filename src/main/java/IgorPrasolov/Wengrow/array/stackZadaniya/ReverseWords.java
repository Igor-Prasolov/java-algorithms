package IgorPrasolov.Wengrow.array.stackZadaniya;

import java.util.ArrayDeque;
import java.util.Deque;

public class ReverseWords {
    public static String reverseWords(String s) {
        if (s.isBlank()) {
            return "ошибка строка пустая";
        }
        String[] arr = s.split(" ");

        Deque<String> deque = new ArrayDeque<>();
        for (String v : arr) {
            deque.push(v);
        }
        System.out.println(deque);


        StringBuilder sb = new StringBuilder();
        while (!deque.isEmpty()) {
            sb.append(deque.pop()).append(" ");
        }

        return sb.substring(0, sb.length() - 1);
    }

    public static void main(String[] args) {
        String s = "Java is very interesting";
        System.out.println(reverseWords(s));
    }
}
