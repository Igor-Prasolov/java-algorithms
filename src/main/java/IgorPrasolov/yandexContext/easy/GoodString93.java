package IgorPrasolov.yandexContext.easy;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class GoodString93 {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        int num = Integer.parseInt(reader.readLine());
        long sum = 0;

        int[] nums = new int[num]; //3

        for (int i = 0; i < num; i++) {
            nums[i] = Integer.parseInt(reader.readLine());
            if (i == 0) {
                continue;
            }
            if (nums[i] <= nums[i - 1]) {
                sum += nums[i];
                continue;
            }
            sum += nums[i - 1];

        }

        System.out.println(sum);
        /*
        Пример ввода и вывода числа n, где -10^9 < n < 10^9:
        int n = Integer.parseInt(reader.readLine());
        writer.write(String.valueOf(n));
        */

        reader.close();
        writer.close();
    }
}


