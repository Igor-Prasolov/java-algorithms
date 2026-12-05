package IgorPrasolov.core.stream;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class z20 {
    public static void main(String[] args) {

        User3 u1 = new User3(1L, "Anya", true, List.of(
                new Order3(1L, 1500, Order3.Status.PAID),
                new Order3(2L, 3000, Order3.Status.PAID),
                new Order3(3L, 800, Order3.Status.NEW)
        ));

        User3 u2 = new User3(2L, "Tanya", false, List.of(
                new Order3(4L, 5000, Order3.Status.PAID)
        ));

        User3 u3 = new User3(3L, "Sonya", true, List.of(
                new Order3(5L, 2500, Order3.Status.PAID),
                new Order3(6L, 1200, Order3.Status.CANCELLED),
                new Order3(7L, 4000, Order3.Status.PAID)
        ));

        User3 u4 = new User3(4L, "Katya", true, List.of(
                new Order3(8L, 700, Order3.Status.PAID),
                new Order3(9L, 1800, Order3.Status.PAID)
        ));

        List<User3> users = List.of(u1, u2, u3, u4);

        Map<String, List<Long>> map = users.stream()
                .filter(User3::isActive)
                .flatMap(user3 -> user3.getOrders().stream()
                        .filter(order -> order.getStatus() == Order3.Status.PAID
                        && order.getAmount() > 1000)
                        .map(order3 -> Map.entry(user3.getName(), order3.getId())))
                .collect(Collectors.groupingBy(
                        Map.Entry::getKey,
                        Collectors.mapping(
                                Map.Entry::getValue,
                                Collectors.toList()
                        )
                ));

        System.out.println(map);
    }
}

@Getter
@AllArgsConstructor
class User3 {
    private Long id;
    private String name;
    private boolean active;
    private List<Order3> orders;
}

@Getter
@AllArgsConstructor
class Order3 {
    private Long id;
    private int amount;
    private Status status;

    enum Status {
        PAID, NEW, CANCELLED
    }
}
