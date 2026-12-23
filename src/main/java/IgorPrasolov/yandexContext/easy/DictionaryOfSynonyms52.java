package IgorPrasolov.yandexContext.easy;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.HashMap;

public class DictionaryOfSynonyms52 {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        int num = Integer.parseInt(reader.readLine());

        HashMap<String, String> map = new HashMap<>();
        for (int i = 0; i < num; i++) {
            String[] strings = reader.readLine().split(" ");
            map.put(strings[0], strings[1]);
            map.put(strings[1], strings[0]);
        }

        System.out.println(map.get(reader.readLine()));


        /*
        Пример ввода и вывода числа n, где -10^9 < n < 10^9:
        int n = Integer.parseInt(reader.readLine());
        writer.write(String.valueOf(n));
        */

        reader.close();
        writer.close();
    }
}

