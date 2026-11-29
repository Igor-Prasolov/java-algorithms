package IgorPrasolov.Wengrow.array.stackZadaniya;

import java.util.ArrayDeque;
import java.util.Deque;

public class BracketLinter {
    public static String bracketLinter(String string) {
        char[] arr = string.toCharArray();
        Deque<Character> deque = new ArrayDeque<>();

        for (char ch : arr) {
            if (ch == '(' || ch == '[' || ch == '{') {
                deque.push(ch);
            }

            if (ch == ')' || ch == ']' || ch == '}') {
                if (deque.isEmpty()) {
                    return "ошибка пустой стек";
                }

                switch (ch) {
                    case ')' -> {
                        if (deque.peek() == '(') {
                            deque.pop();
                            break;
                        }
                        return "вершина " + deque.peek() + " а пришло )";
                    }
                    case ']' -> {
                        if (deque.peek() == '[') {
                            deque.pop();
                            break;
                        }
                        return "вершина " + deque.peek() + " а пришло ]";
                    }
                    case '}' -> {
                        if (deque.peek() == '{') {
                            deque.pop();
                            break;
                        }
                        return "вершина " + deque.peek() + " а пришло }";
                    }
                }
            }
        }
        if (!deque.isEmpty()) {
            return "ошибка стек не пустой " + deque.peek();
        }
        return "норм";
    }

    public static void main(String[] args) {
        String string = "(var x = {y: [1, 2, 3]})";
        String string2 = "(var x = {y: [1, 2, 3]}";
        String string3 = "(var x = {y: [1, 2, 3})";
        String string4 = ")var x {})";

        System.out.println(bracketLinter(string));
        System.out.println(bracketLinter(string2));
        System.out.println(bracketLinter(string3));
        System.out.println(bracketLinter(string4));
    }
}
