package IgorPrasolov.yandexContext.medium;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class Tourism210 {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        int[] nums = new int[Integer.parseInt(reader.readLine())];

        for (int i = 0; i < nums.length; i++) {
            String[] line = reader.readLine().split(" ");
            nums[i] = Integer.parseInt(line[1]);
        }

        int[] counterSumLeftToRight = new int[nums.length];
        counterSumLeftToRight[0] = 0;
        int secondSum = 0;
        for (int i = 1; i < counterSumLeftToRight.length; i++) {
            int current = nums[i];
            if (current > nums[i - 1]) {
                int res = current - nums[i - 1];
                secondSum += res;
                counterSumLeftToRight[i] = secondSum;
            } else {
                counterSumLeftToRight[i] = secondSum;
            }
        }

        int[] counterSumRightToLeft = new int[nums.length];
        counterSumRightToLeft[nums.length - 1] = 0;
        int secSum = 0;
        for (int i = counterSumRightToLeft.length - 2; i >= 0; i--) {
            int current = nums[i + 1];
            if (current < nums[i]) {
                int res = nums[i] - current;
                secSum += res;
                counterSumRightToLeft[i] = secSum;
            } else {
                counterSumRightToLeft[i] = secSum;
            }
        }


        int count = Integer.parseInt(reader.readLine());
        int c = 1;

        while (c <= count) {
            int accum = 0;
            String[] s = reader.readLine().split(" ");
            int left = Integer.parseInt(s[0]);
            int right = Integer.parseInt(s[1]);
            if (left > right) {
                accum += counterSumRightToLeft[right - 1] - counterSumRightToLeft[left - 1];
                System.out.println(accum);
                c++;
                continue;
            }
            accum += counterSumLeftToRight[right - 1] - counterSumLeftToRight[left - 1];

            System.out.println(accum);
            c++;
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

