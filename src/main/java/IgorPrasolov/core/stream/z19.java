package IgorPrasolov.core.stream;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

public class z19 {
    public static void main(String[] args) {
        Order2 o1 = new Order2(1l, 500, Order2.Status.PAID);
        Order2 o2 = new Order2(2l, 3000, Order2.Status.PAID);
        Order2 o3 = new Order2(3l, 1200, Order2.Status.CANCELLED);
        Order2 o4 = new Order2(4l, 6000, Order2.Status.PAID);
        Order2 o5 = new Order2(5l, 2000, Order2.Status.PAID);
        Order2 o6 = new Order2(6l, 4500, Order2.Status.NEW);
        Order2 o7 = new Order2(7l, 1700, Order2.Status.PAID);
        Order2 o8 = new Order2(8l, 1500, Order2.Status.PAID);

        User2 u1 = new User2(1l, "Anya", List.of(o1, o2, o3), true);
        User2 u2 = new User2(2l, "Tanya", List.of(o4), false);
        User2 u3 = new User2(3l, "Sonya", List.of(o5, o6, o7), true);
        User2 u4 = new User2(4l, "Katya", List.of(o8), true);

        int sum = Stream.of(u1, u2, u3, u4)
                .filter(User2::isActive)
                .flatMap(user -> user.getOrders().stream()
                        .filter(o -> o.getStatus() == Order2.Status.PAID
                        && o.getAmount() > 1500))
                .map(Order2::getAmount)
                .reduce(0, (a, b) -> a + b);

        System.out.println(sum);

        List<String> stringList = Stream.of(u1, u2, u3, u4)
                .filter(u -> u.isActive())
                .flatMap(user -> user.getOrders().stream()
                        .filter(o -> o.getStatus() == Order2.Status.PAID
                        && o.getAmount() > 1500)
                        .map(order -> user.getName()))
                .distinct()
                .sorted()
                .toList();

        System.out.println(stringList);

    }
}

@AllArgsConstructor
@Getter
class Order2 {
    private Long id;
    private int amount;
    private Status status;

    enum Status {
        PAID, NEW, CANCELLED;
    }
}

@AllArgsConstructor
@Getter
class User2 {
    private Long id;
    private String name;
    private List<Order2> orders;
    private boolean active;

}
