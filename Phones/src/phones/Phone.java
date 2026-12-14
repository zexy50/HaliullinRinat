package phones;

public abstract class Phone {
    private String model;
    private int battery;

    public Phone(String model, int battery) {
        this.model = model;

        if (battery < 0) {
            this.battery = 0;
        } else if (battery > 100) {
            this.battery = 100;
        } else {
            this.battery = battery;
        }
    }

    public String getModel() {
        return model;
    }

    public int getBattery() {
        return battery;
    }

    public void charge(int amount) {
        if (amount > 0) {
            if (amount > 100 - battery) {
                battery = 100;
            } else {
                battery += amount;
            }
        }
    }

    public void printInfo() {
        System.out.println("Модель: " + model);
        System.out.println("Особенности: " + getFeatures());
        System.out.println("Заряд: " + battery);
    }

    protected boolean spendBattery(int amount) {
        if (amount > 0 && battery >= amount) {
            battery -= amount;
            return true;
        }

        return false;
    }

    public abstract String getFeatures();
}