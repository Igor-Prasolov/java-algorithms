package IgorPrasolov.core.lambda.syntax;

import java.util.ArrayList;
import java.util.List;

public class Zadanie5 {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();

        StringAction stringAction = x -> list.add(x);

        System.out.println(list);
        stringAction.execute("Java");
        stringAction.execute("Spring");
        stringAction.execute("Hibernate");

        System.out.println(list);


    }
}

interface StringAction {
    void execute(String value);
}
