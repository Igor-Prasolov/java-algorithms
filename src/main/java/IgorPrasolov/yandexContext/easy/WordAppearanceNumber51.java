package IgorPrasolov.yandexContext.easy;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.HashMap;
import java.util.Map;

public class WordAppearanceNumber51 {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        Map<String, Integer> map = new HashMap<>();
        String line;
        while ((line = reader.readLine()) != null) {
            String[] strings = line.split(" ");
            for (String s : strings) {
                if (s.isEmpty()) {
                    continue;
                }
                System.out.print(map.getOrDefault(s, 0) + " ");
                map.put(s, map.getOrDefault(s, 0) + 1);
            }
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

