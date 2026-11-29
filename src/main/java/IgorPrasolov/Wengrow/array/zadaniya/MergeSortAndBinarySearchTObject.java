package IgorPrasolov.Wengrow.array.zadaniya;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

class Dog implements Comparable<Dog>{

    private final String nickname;

    public Dog(String nickname){
        this.nickname = nickname;
    }

    @Override
    public String toString() {
        return nickname;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Dog dog = (Dog) o;
        return Objects.equals(nickname, dog.nickname);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(nickname);
    }

    @Override
    public int compareTo(Dog o) {
        return this.nickname.compareTo(o.nickname);
    }

}

public class MergeSortAndBinarySearchTObject {

    static int counter = 0;

    public static void main(String[] args) {
        List<Dog> unsortedDogs = Stream.of(
                        "Дружок", "Пушок", "Тузик", "Ромео",
                        "Белка", "Стрелка", "Бобик", "Афоня",
                        "Волчок")
                .map(Dog::new)
                .collect(Collectors.toList());

        // найдите Белку
        Dog dog = new Dog("Белка");
        String result = search(unsortedDogs, dog)
                .map(d -> "А вот и собака по кличке " + d + " нашлась")
                .orElseGet(() -> "Нет собаки по кличке " + dog + " :(");

        System.out.println(result);
        System.out.println(counter);
    }

    private static <T extends Comparable<T>> Optional<T> search(List<T> unsortedList, T searchObject) {
        List<T> sortedList = mergeSort(unsortedList);
        int idx = binarySearch(sortedList, searchObject);
        if (idx == -1) {
            return Optional.empty();
        }

        return Optional.of(sortedList.get(idx));
    }

    private static <T extends Comparable<T>> List<T> mergeSort(List<T> list) {
        counter++;
        if (list.size() <= 1) {
            return list;
        }

        List<T> left = list.subList(0, list.size() / 2);
        List<T> right = list.subList(list.size() / 2, list.size());

        List<T> sortedList = new ArrayList<>();

        left = mergeSort(left);
        right = mergeSort(right);

        int leftIdx = 0;
        int rightIdx = 0;

        while (leftIdx < left.size() && rightIdx < right.size()) {
            if (left.get(leftIdx).compareTo(right.get(rightIdx)) <= 0) {
                sortedList.add(left.get(leftIdx));
                leftIdx++;
            } else {
                sortedList.add(right.get(rightIdx));
                rightIdx++;
            }
        }
        while (leftIdx < left.size()) {
            sortedList.add(left.get(leftIdx));
            leftIdx++;
        }
        while (rightIdx < right.size()) {
            sortedList.add(right.get(rightIdx));
            rightIdx++;
        }

        return sortedList;
    }

    private static <T extends Comparable<T>> int binarySearch(List<T> sortedList, T searchObject) {
        counter++;
        int left = 0;
        int right = sortedList.size() - 1;

        while (left <= right) {
            int mid = (left + right) / 2;
            int value = sortedList.get(mid).compareTo(searchObject);
            if (value == 0) {
                return mid;
            }
            if (value < 0) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return -1;
    }
}


