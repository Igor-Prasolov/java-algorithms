package IgorPrasolov.yandexContext.easy;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.HashMap;
import java.util.Map;

public class Keyboard69 {

    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        reader.readLine();
        String[] line = reader.readLine().split(" ");
        int[] nums = new int[line.length];
        for (int i = 0; i < line.length; i++) {
            nums[i] = Integer.parseInt(line[i]);
        }

        reader.readLine();

        String[] line2 = reader.readLine().split(" ");
        Map<String, Integer> map = new HashMap<>();

        for (int i = 0; i < line2.length; i++) {
            map.put(line2[i], map.getOrDefault(line2[i], 0) + 1);
        }

        for (int i = 0; i < nums.length; i++) {
            int currentValue = map.getOrDefault(String.valueOf(i + 1), 0);
            if (nums[i] < currentValue) {
                System.out.println("YES");
                continue;
            }
            System.out.println("NO");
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
