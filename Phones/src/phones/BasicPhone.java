package phones;

public class BasicPhone extends Phone
        implements CallCapable, PhotoCapable {

    public BasicPhone(String model, int battery) {
        super(model, battery);
    }

    @Override
    public String getFeatures() {
        return "Обычный телефон";
    }

    @Override
    public boolean call() {
        return spendBattery(10);
    }

    @Override
    public boolean takePhoto() {
        return spendBattery(5);
    }
}