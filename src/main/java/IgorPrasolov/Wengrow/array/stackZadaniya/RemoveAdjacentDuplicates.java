package IgorPrasolov.Wengrow.array.stackZadaniya;

import java.util.ArrayDeque;
import java.util.Deque;

public class RemoveAdjacentDuplicates {
    public static String removeAdjacentDuplicates(String s) {
        if (s.isBlank()) {
            return "Строка пустая";
        }
        char[] ch = s.toCharArray();

        Deque<Character> deque = new ArrayDeque<>();

        int left = 0;
        while (left < ch.length) {
            if (!deque.isEmpty()) {
                if (deque.peek() == ch[left]) {
                    deque.pop();
                    left++;
                    continue;
                }
            }
            deque.push(ch[left]);
            left++;
        }
        System.out.println(deque);

        StringBuilder sb = new StringBuilder();
        for (char v : deque) {
            sb.append(v);
        }

        return sb.reverse().toString();
    }

    public static void main(String[] args) {
        String s = "abbaca";
        System.out.println(removeAdjacentDuplicates(s));
    }
}
