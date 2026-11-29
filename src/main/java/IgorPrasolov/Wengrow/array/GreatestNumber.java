package IgorPrasolov.Wengrow.array;

public class GreatestNumber {
    public static int greatestNumber(int[] array) {
        int max = array[0];
        for (int v : array) {
            if (max < v) {
                max = v;
            }
        }
        return max;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 64, 3, 4, 5, 16, 32};
        System.out.println(greatestNumber(arr));

    }
}
