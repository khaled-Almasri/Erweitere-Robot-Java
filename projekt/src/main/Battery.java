import java.util.Random;

public class Battery extends Device {

    private double batteryLevel;

    public Battery() {
        super();
        Random random = new Random();
        this.batteryLevel = random.nextDouble() * 100; // Zufälliger Wert zwischen 0 und 100
    }

    @Override
    void powerOn() {
        this.powerOn = true;
    }

    @Override
    void powerOff() {
        this.powerOn = false;
    }

    public double getBatteryLevel() {
        return batteryLevel;
    }

    public void decreaseBatteryLevel(double amount) {
        batteryLevel = Math.max(0, batteryLevel - amount); // Verhindert, dass der Wert unter 0 fällt
    }

    @Override
    public String toString() {
        return String.format("Battery Level: %.2f%%", batteryLevel);
    }
}
