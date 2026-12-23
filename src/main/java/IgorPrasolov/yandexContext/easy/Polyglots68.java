package IgorPrasolov.yandexContext.easy;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Polyglots68 {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        int countStudent = Integer.parseInt(reader.readLine());
        Map<String, Integer> map = new HashMap<>();

        for (int i = 0; i < countStudent; i++) {
            int num = Integer.parseInt(reader.readLine());
            for (int j = 0; j < num; j++) {
                String line = reader.readLine();
                map.put(line, map.getOrDefault(line, 0) + 1);
            }
        }

        List<String> listOne = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            if (entry.getValue() == countStudent) {
                listOne.add(String.valueOf(entry.getKey()));
            }
        }

        System.out.println(listOne.size());
        for (String s : listOne) {
            System.out.println(s);
        }

        System.out.println(map.size());
        for (String s : map.keySet()) {
            System.out.println(s);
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

