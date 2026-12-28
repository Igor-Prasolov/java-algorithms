package IgorPrasolov.yandexContext.easy;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.*;

public class DiegoCollector245 {

    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        int n = Integer.parseInt(reader.readLine());

        String[] line = reader.readLine().split(" ");
        Set<Integer> remDuplicate = new HashSet<>();
        for (int i = 0; i < n; i++) {
            remDuplicate.add(Integer.parseInt(line[i]));
        }
        List<Integer> newList = new ArrayList<>(remDuplicate);
        Collections.sort(newList);

        int b = Integer.parseInt(reader.readLine());

        String[] line2 = reader.readLine().split(" ");
        for (int i = 0; i < b; i++) {
            System.out.println(binarySearchCounter(newList, Integer.parseInt(line2[i])));
        }
        /*
        Пример ввода и вывода числа n, где -10^9 < n < 10^9:
        int n = Integer.parseInt(reader.readLine());
        writer.write(String.valueOf(n));
        */

        reader.close();
        writer.close();
    }

    public static int binarySearchCounter(List<Integer> sortedList, int searchValue) {
        int left = 0;
        int right = sortedList.size() - 1;

        while (left <= right) {
            int mid = (left + right) / 2;
            int midValue = sortedList.get(mid);

            if (searchValue == midValue) {
                return mid;
            }
            if (searchValue < midValue) {
                right = mid - 1;
            }
            if (searchValue > midValue) {
                left = mid + 1;
            }
        }
        return left;
    }
}
