package IgorPrasolov.yandexContext.easy;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class DetermineSequenceType59 {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));


        int num;
        int first = Integer.parseInt(reader.readLine());

        boolean CONSTANT = true;
        boolean ASCENDING = true;
        boolean WEAKLY_ASCENDING = true;
        boolean DESCENDING = true;
        boolean WEAKLY_DESCENDING = true;

        while ((num = Integer.parseInt(reader.readLine())) != -2000000000) {
            if (first != num) {
                CONSTANT = false;
            }

            if (first > num) {
                ASCENDING = false;
                WEAKLY_ASCENDING = false;
            }
            if (first >= num) {
                ASCENDING = false;
            }
            if (first < num) {
                DESCENDING = false;
                WEAKLY_DESCENDING = false;
            }
            if (first <= num) {
                DESCENDING = false;
            }
            first = num;
        }

        if (CONSTANT) {
            System.out.println("CONSTANT");
            return;
        }
        if (ASCENDING) {
            System.out.println("ASCENDING");
            return;
        }
        if (DESCENDING) {
            System.out.println("DESCENDING");
            return;
        }
        if (WEAKLY_ASCENDING) {
            System.out.println("WEAKLY ASCENDING");
            return;
        }
        if (WEAKLY_DESCENDING) {
            System.out.println("WEAKLY DESCENDING");
            return;
        }
        System.out.println("RANDOM");




        /*
        Пример ввода и вывода числа n, где -10^9 < n < 10^9:
        int n = Integer.parseInt(reader.readLine());
        writer.write(String.valueOf(n));
        */

        reader.close();
        writer.close();
    }
}

