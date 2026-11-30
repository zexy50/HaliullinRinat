package animals;

public class Dog extends Animal {

    public Dog(String name, int energy) {
        super(name, energy);
    }

    @Override
    public void makeSound() {
        System.out.println(getName() + ": Гав");
    }

    @Override
    public boolean play() {
        return spendEnergy(20);
    }

    @Override
    public void printInfo() {
        System.out.println("Собака");
        super.printInfo();
    }
}