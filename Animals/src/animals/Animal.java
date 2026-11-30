package animals;

public class Animal {
    private String name;
    private int energy;

    public Animal(String name, int energy) {
        this.name = name;
        this.energy = energy;
    }

    public Animal(String name) {
        this(name, 50);
    }

    public String getName() {
        return name;
    }

    public int getEnergy() {
        return energy;
    }

    public void feed(int amount) {
        if (amount > 0) {
            if (amount > 100 - energy) {
                energy = 100;
            } else {
                energy += amount;
            }
        }
        
    }

    public void rest() {
        energy += 10;

        if (energy > 100) {
            energy = 100;
        }
    }

    public void makeSound() {
        System.out.println("Животное издаёт звук");
    }

    public void printInfo() {
        System.out.println("Имя: " + name);
        System.out.println("Энергия: " + energy);
    }

    protected boolean spendEnergy(int amount) {
        if (amount > 0 && energy >= amount) {
            energy -= amount;
            return true;
        }

        return false;
    }

    public boolean play() {
        return spendEnergy(10);
    }
}