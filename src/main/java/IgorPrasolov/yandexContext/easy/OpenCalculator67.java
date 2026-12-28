package IgorPrasolov.yandexContext.easy;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.HashSet;
import java.util.Set;

public class OpenCalculator67 {

    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        String[] line = reader.readLine().split(" ");
        Set<Integer> set = new HashSet<>();
        for (String s : line) {
            set.add(Integer.parseInt(s));
        }

        char[] arr = reader.readLine().toCharArray();
        Set<Integer> setArr = new HashSet<>();

        for (char ch : arr) {
            setArr.add(Integer.parseInt(String.valueOf(ch)));
        }

        int counter = 0;
        for (Integer i : setArr) {
            if (!set.contains(i)) {
                counter++;
            }
        }

        System.out.println(counter);
        /*
        Пример ввода и вывода числа n, где -10^9 < n < 10^9:
        int n = Integer.parseInt(reader.readLine());
        writer.write(String.valueOf(n));
        */

        reader.close();
        writer.close();
    }
}

