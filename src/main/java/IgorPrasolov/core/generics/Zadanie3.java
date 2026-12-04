package IgorPrasolov.core.generics;

import java.util.ArrayList;
import java.util.List;

public class Zadanie3 {
    public static void main(String[] args) {
        List<Dog> dogs = new ArrayList<>();
        dogs.add(new Dog("ABC"));
        dogs.add(new Dog("CAB"));

        List<Animal> animals = new ArrayList<>();
        List<Object> objects = new ArrayList<>();

        AnimalUtils.printNames(dogs);
        AnimalUtils.copyAnimals(dogs, animals);
        AnimalUtils.copyAnimals(dogs, objects);
    }
}
class Animal {
    private final String name;

    public Animal(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

class Dog extends Animal {
    public Dog(String name) {
        super(name);
    }
}

class Cat extends Animal {
    public Cat(String name) {
        super(name);
    }
}

class AnimalUtils {
    public static void printNames(List<? extends Animal> list) {
        for (Animal a : list) {
            System.out.println(a.getName());
        }
    }
    public static void copyAnimals(List<? extends Animal> source,
                                   List<? super Animal> destination) {
        for (Animal a : source) {
            destination.add(a);
        }
    }
}
