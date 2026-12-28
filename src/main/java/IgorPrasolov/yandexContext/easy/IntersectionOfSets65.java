package IgorPrasolov.yandexContext.easy;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;


public class IntersectionOfSets65 {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        String[] line = reader.readLine().split(" ");
        Set<Integer> set = new HashSet<>();

        for (String num : line) {
            set.add(Integer.parseInt(num));
        }

        String[] line2 = reader.readLine().split(" ");

        Set<Integer> sortedSet = new TreeSet<>();

        for (String s : line2) {
            if (set.contains(Integer.parseInt(s))) {
                sortedSet.add(Integer.parseInt(s));
            }
        }

        boolean first = true;
        for (Integer i : sortedSet) {
            if (first) {
                first = false;
                System.out.print(i);
                continue;
            }
            System.out.print(" " + i);
        }
        /*
        Пример ввода и вывода числа n, где -10^9 < n < 10^9:
        int n = Integer.parseInt(reader.readLine());
        writer.write(String.valueOf(n));
        */
        reader.close();
        writer.close();
    }
}

