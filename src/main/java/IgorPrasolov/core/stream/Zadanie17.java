package IgorPrasolov.core.stream;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

public class Zadanie17 {
    public static void main(String[] args) {

        Order ord1 = new Order(1L, 500);
        Order ord2 = new Order(2L, 1500);
        Order ord3 = new Order(3L, 2000);
        Order ord4 = new Order(4L, 300);
        Order ord5 = new Order(5L, 1200);

        User us1 = new User("Anya", List.of(ord1, ord2));
        User us2 = new User("Tanya", List.of(ord3, ord4));
        User us3 = new User("Sonya", List.of(ord5));

        List<Long> sumOrder = Stream.of(us1, us2, us3)
                .flatMap(user -> user.getOrders().stream()
                        .filter(order -> order.getAmount() > 1000))
                .sorted(Comparator.comparing(Order::getId))
                .map(Order::getId)
                .toList();

        System.out.println(sumOrder);

    }
}


@AllArgsConstructor
@Getter
class Order {
    private Long id;
    private int amount;
}

@AllArgsConstructor
@Getter
class User {
    String name;
    List<Order> orders;
}
