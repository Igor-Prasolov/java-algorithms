package IgorPrasolov.core.generics;



public class Zadanie1 {
    public static void main(String[] args) {
        Pair<String> names = new Pair<>("ABV", "BCA");
        Pair.printPair(names.getFirst(), names.getSecond());

        names.swap();

        Pair.printPair(names.getFirst(), names.getSecond());

        Pair<Number> a = new Pair<>(10, 3.14);

      //  Pair<Integer> b = new Pair<>(10, 3.14);

        Pair<Object> c = new Pair<>("Java", 100);
    }
}

class Pair<T> {
    private T first;
    private T second;

    public Pair(T first, T second) {
        this.first = first;
        this.second = second;
    }

    public T getFirst() {
        return first;
    }

    public T getSecond() {
        return second;
    }

    public void swap() {
        T res = second;
        this.second = first;
        this.first = res;
    }

    public static <V> void printPair(V first, V second) {
        System.out.println("first value: " + first + "\nsecond value: " + second);
    }
}
