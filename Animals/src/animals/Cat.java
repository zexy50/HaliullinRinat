package animals;

public class Cat extends Animal {

    public Cat(String name) {
        super(name);
    }

    @Override
    public void makeSound() {
        System.out.println(getName() + ": Мяу!");
    }

    @Override
    public boolean play() {
        return spendEnergy(15);
    }

    @Override
    public void rest() {
        super.rest();
        System.out.println(getName() + " поспала");
    }

    @Override
    public void printInfo() {
        System.out.println("Кошка");
        super.printInfo();
    }
}