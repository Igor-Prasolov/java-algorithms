package IgorPrasolov.yandexContext.easy;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class NearestNumber191 {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        int len = Integer.parseInt(reader.readLine());
        String[] line = reader.readLine().split(" ");
        int search = Integer.parseInt(reader.readLine());
        int res = Integer.parseInt(line[0]);
        int min = Math.abs(search - res);

        for (int i = 1; i < len; i++) {
            int current = search - Integer.parseInt(line[i]); //2000
            if (current == 0) {
                System.out.println(line[i]);
                return;
            }
            if (current < 0) {
                current *= -1;
            }
            if (current < min) {
                min = current;
                res = Integer.parseInt(line[i]);
            }
        }
        System.out.println(res);

        /*
        Пример ввода и вывода числа n, где -10^9 < n < 10^9:
        int n = Integer.parseInt(reader.readLine());
        writer.write(String.valueOf(n));
        */

        reader.close();
        writer.close();
    }
}


