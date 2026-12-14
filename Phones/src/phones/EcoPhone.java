package phones;

public class EcoPhone extends Phone
        implements CallCapable, PhotoCapable {

    public EcoPhone(String model, int battery) {
        super(model, battery);
    }

    @Override
    public String getFeatures() {
        return "Экономичный телефон";
    }

    @Override
    public boolean call() {
        return spendBattery(5);
    }

    @Override
    public boolean takePhoto() {
        return spendBattery(2);
    }
}