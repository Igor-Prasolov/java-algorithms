package IgorPrasolov.yandexContext.easy;

import java.io.*;

public class GreaterThanBothNeighbors193 {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        String[] line = reader.readLine().split(" ");
        int[] nums = new int[line.length];
        for (int i = 0; i < line.length; i++) {
            nums[i] = Integer.parseInt(line[i]);
        }

        int count = 0;

        for (int i = 1; i < nums.length - 1; i++) {
            if (nums[i] > nums[i -1] && nums[i] > nums[i + 1]) {
                count++;
            }
        }
        System.out.println(count);


        /*
        Пример ввода и вывода числа n, где -10^9 < n < 10^9:
        int n = Integer.parseInt(reader.readLine());
        writer.write(String.valueOf(n));
        */

        reader.close();
        writer.close();
    }
}

