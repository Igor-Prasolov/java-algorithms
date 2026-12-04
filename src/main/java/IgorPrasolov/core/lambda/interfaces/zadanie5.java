package IgorPrasolov.core.lambda.interfaces;

import java.util.function.Supplier;

public class zadanie5 {
    public static String getUsername(String name, Supplier<String> supplier) {
        if (name != null) {
            return name;
        }
        return supplier.get();
    }

    public static void main(String[] args) {
        Supplier<String> defName = () -> "Guest";

        System.out.println(getUsername("ABC", defName));
        System.out.println(getUsername(null, defName));
    }
}
