package IgorPrasolov.yandexContext.medium;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class LargestProductOfTwoNumbers195 {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        String[] line = reader.readLine().split(" ");

        if (line.length > 100_000 || line.length < 2) {
            return;
        }

        int max;
        int secondMax;
        int min;
        int secondMin;

        if (Integer.parseInt(line[0]) > Integer.parseInt(line[1])) {
            max = Integer.parseInt(line[0]);
            secondMax = Integer.parseInt(line[1]);
            min = Integer.parseInt(line[1]);
            secondMin = Integer.parseInt(line[0]);
        } else {
            max = Integer.parseInt(line[1]);
            secondMax = Integer.parseInt(line[0]);
            min = Integer.parseInt(line[0]);
            secondMin = Integer.parseInt(line[1]);
        }

        for (int i = 2; i < line.length; i++) {
            int current = Integer.parseInt(line[i]);


            if (current > max) {
                secondMax = max;
                max = current;
                continue;
            }
            if (current > secondMax) {
                secondMax = current;

            }
            if (current < min) {
                secondMin = min;
                min = current;
                continue;
            }
            if (current < secondMin) {
                secondMin = current;
            }
        }

        if (secondMin < 0 && min < 0) {
            long totalMax = (long) max * secondMax;
            long totalMin = (long) min * secondMin;

            if (totalMin > totalMax) {
                System.out.print(min + " " + secondMin);
                return;
            }
            System.out.print(secondMax + " " + max);
            return;
        }

        System.out.println(secondMax + " " + max);

        /*
        Пример ввода и вывода числа n, где -10^9 < n < 10^9:
        int n = Integer.parseInt(reader.readLine());
        writer.write(String.valueOf(n));
        */

        reader.close();
        writer.close();
    }
}

