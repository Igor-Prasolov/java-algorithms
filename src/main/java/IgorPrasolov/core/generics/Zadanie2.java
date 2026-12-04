package IgorPrasolov.core.generics;

public class Zadanie2 {
    public static void main(String[] args) {
        EntityBox<User> userEntityBox = new EntityBox<>(new User(77, "ABC"));
        EntityBox<Order> orderEntityBox = new EntityBox<>(new Order(49, 100));

        System.out.println(userEntityBox.getValue());
        System.out.println(orderEntityBox.getValue());

        userEntityBox.setValue(new User(1, "AAA"));
        orderEntityBox.setValue(new Order(2, 10));


        System.out.println(userEntityBox.getValue());
        System.out.println(orderEntityBox.getValue());

    }
}

class User implements Identifiable {
    private long id;
    private String name;

    public User(long id, String name) {
        this.id = id;
        this.name = name;
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "User {" + getId() +
                ", " + getName() + "}";
    }

}

class Order implements Identifiable {
    private long id;
    private long amount;

    public Order(long id, long amount) {
        this.id = id;
        this.amount = amount;
    }

    public long getId() {
        return id;
    }

    public long getAmount() {
        return amount;
    }

    @Override
    public String toString() {
        return "Order {" + getId() +
                ", " + getAmount() + "}";
    }
}

class EntityBox<T extends Identifiable> {
    private T value;

    public EntityBox(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }

    public long getId() {
        return value.getId();
    }

    public void setValue(T value) {
        this.value = value;
    }
}

interface Identifiable {
    long getId();
}
