package IgorPrasolov.yandexContext.medium;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class HardestLetter281 {

    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        reader.readLine();

        char[] arr = reader.readLine().toCharArray();

        String[] line = reader.readLine().split(" ");

        int res = 0;
        int max = Integer.parseInt(line[0]);

        for (int i = 1; i < line.length; i++) {
            int current = Integer.parseInt(line[i]) - Integer.parseInt(line[i - 1]);
            if (current < 0) {
                current *= -1;
            }
            if (current >= max) {
                max = current;
                res = i;
            }
        }

        System.out.println(arr[res]);

        /*
        Пример ввода и вывода числа n, где -10^9 < n < 10^9:
        int n = Integer.parseInt(reader.readLine());
        writer.write(String.valueOf(n));
        */

        reader.close();
        writer.close();
    }
}
