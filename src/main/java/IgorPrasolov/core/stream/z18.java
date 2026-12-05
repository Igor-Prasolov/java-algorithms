package IgorPrasolov.core.stream;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

public class z18 {
    public static void main(String[] args) {
        Order1 o1 = new Order1(10l, 1500, Order1.Status.PAID);
        Order1 o2 = new Order1(11l, 500, Order1.Status.PAID);
        Order1 o3 = new Order1(12l, 3000, Order1.Status.NEW);
        Order1 o4 = new Order1(13l, 2500, Order1.Status.PAID);
        Order1 o5 = new Order1(14l, 4000, Order1.Status.CANCELLED);
        Order1 o6 = new Order1(15l, 1200, Order1.Status.PAID);
        Order1 o7 = new Order1(16l, 5000, Order1.Status.PAID);

        User1 u1 = new User1(1l, "Anya", List.of(o1, o2, o3));
        User1 u2 = new User1(2l, "Tanya", List.of(o4, o5));
        User1 u3 = new User1(2l, "Sonya", List.of(o6, o7));

        List<Long> longList = Stream.of(u1, u2, u3)
                .flatMap(user -> user.getOrders().stream()
                        .filter(s -> s.getStatus().equals(Order1.Status.PAID)
                        &&  s.getAmount() > 1000))
                .sorted(Comparator.comparing(Order1::getAmount).reversed())
                .map(Order1::getId)
                .toList();

        System.out.println(longList);
    }
}

@AllArgsConstructor
@Getter
class Order1 {
    private Long id;
    private int amount;
    private Status status;

    enum Status {
        PAID, NEW, CANCELLED;
    }
}

@AllArgsConstructor
@Getter
class User1 {
    Long id;
    String name;
    List<Order1> orders;
}
