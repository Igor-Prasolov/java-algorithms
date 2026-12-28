package IgorPrasolov.yandexContext.medium;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class SymmetricSequence61 {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        reader.readLine();
        String[] line = reader.readLine().split(" ");

        int counter = 0;

        for (int i = 0; i < line.length; i++) {
            int right = line.length - 1;
            int left = i;
            while (left <= right) {
                if (!line[left].equals(line[right])) {
                    break;
                }
                left++;
                right--;
            }
            if (left > right) {
                System.out.println(i);
                counter = i;
                break;
            }
        }

        boolean first = true;
        for (int i = counter - 1; i >= 0; i--) {
            if (first) {
                first = false;
                System.out.print(line[i]);
                continue;
            }
            System.out.print(" " + line[i]);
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

