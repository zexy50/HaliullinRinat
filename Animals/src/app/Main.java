package app;

import animals.Animal;
import animals.Dog;
import animals.Cat;

public class Main {
    public static void main(String[] args) {

        Animal[] animals = {
            new Animal("Бобик", 60),
            new Dog("Щарик", 80),
            new Cat("Барсик")
        };

        for (Animal animal : animals) {

            animal.printInfo();
            animal.makeSound();

            int games = 0;

            while (animal.play()) {
                games++;
            }

            animal.feed(25);
            animal.rest();

            System.out.println("Количество игр: " + games);

            animal.printInfo();
        }


        // Проверка 1

        Animal one = new Animal("Бобик", 90);

        one.feed(30);

        System.out.println("Энергия: " + one.getEnergy());

        // Проверка 2

        one.feed(-20);
        one.feed(0);

        System.out.println("Энергия: " + one.getEnergy());

        // Проверка 3

        Dog dog = new Dog("Шарик", 20);

        System.out.println(dog.play());
        System.out.println("Энергия: " + dog.getEnergy());

        System.out.println(dog.play());
        System.out.println("Энергия: " + dog.getEnergy());

        // Проверка 4
  

        Dog dog1 = new Dog("Барсик", 50);
        Dog dog2 = new Dog("Макс", 50);

        dog1.play();

        System.out.println("Энергия первой собаки: "
                + dog1.getEnergy());

        System.out.println("Энергия второй собаки: "
                + dog2.getEnergy());
    }
}