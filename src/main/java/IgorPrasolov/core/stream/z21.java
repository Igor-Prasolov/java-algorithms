package IgorPrasolov.core.stream;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class z21 {
    public static void main(String[] args) {

        User4 u1 = new User4("Anya", true, List.of(
                new Order4(1L, 1700, Order4.Status.PAID),
                new Order4(2L, 900, Order4.Status.NEW),
                new Order4(3L, 2400, Order4.Status.CANCELLED)
        ));

        User4 u2 = new User4("Tanya", false, List.of(
                new Order4(4L, 8000, Order4.Status.PAID)
        ));

        User4 u3 = new User4("Sonya", true, List.of(
                new Order4(5L, 3200, Order4.Status.PAID),
                new Order4(6L, 1800, Order4.Status.NEW),
                new Order4(7L, 600, Order4.Status.PAID)
        ));

        User4 u4 = new User4("Katya", true, List.of(
                new Order4(8L, 1200, Order4.Status.CANCELLED),
                new Order4(9L, 4100, Order4.Status.NEW)
        ));

        List<User4> users = List.of(u1, u2, u3, u4);

        Map<Order4.Status, List<Order4>> map = users.stream()
                .filter(User4::isActive)
                .flatMap(user4 -> user4.getOrders().stream()
                        .filter(order -> order.getAmount() > 1500))
                .collect(Collectors.groupingBy(Order4::getStatus));

        System.out.println(map);


        Map<Boolean, List<User4>> mapUser = users.stream()
                .collect(Collectors.groupingBy(User4::isActive));

        System.out.println("-----------");
        System.out.println(mapUser);


        Map<Integer, List<Order4>> mapOrd = users.stream()
                .filter(User4::isActive)
                .flatMap(user4 -> user4.getOrders().stream())
                .collect(Collectors.groupingBy(Order4::getAmount));

        System.out.println("-----------");
        System.out.println(mapOrd);

        Map<Order4.Status, List<Long>> mapStatus = users.stream()
                .flatMap(user4 -> user4.getOrders().stream()
                        .filter(order4 -> order4.getAmount() > 1500))
                .collect(Collectors.groupingBy(Order4::getStatus, Collectors.mapping(Order4::getId, Collectors.toList())));

        System.out.println(mapStatus);
    }


}

@Getter
@AllArgsConstructor
class User4 {
    private String name;
    private boolean active;
    private List<Order4> orders;

    @Override
    public String toString() {
        return "User: " + getName();
    }
}

@Getter
@AllArgsConstructor
@ToString
class Order4 {
    private Long id;
    private int amount;
    private Status status;

    enum Status {
        PAID, NEW, CANCELLED
    }
}

