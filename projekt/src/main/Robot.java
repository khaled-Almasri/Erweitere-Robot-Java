import java.util.ArrayList;
import java.util.Random;

/**
 * Diese Klasse repräsentiert unseren Roboter bestehend aus Devices und eine Batterie.
 *
 * @author Nico Hochgeschwender
 */

public class Robot implements RobotActions {
    private ArrayList<Device> devices = new ArrayList<>();
    private final Battery battery;
    private final String version;
    public double planDistance = 0.0;

    public Robot(String version) {
        this.version = version;
        this.battery = new Battery();
    }
    private double computeAverageDistance() {
        double sum = 0;
        int count = 0;

        for (Device device : devices) {
            if (device instanceof DistanceSensor) {
                DistanceSensor sensor = (DistanceSensor) device;
                // Hier wird der Abstand direkt mit `getSample()` abgerufen
                double distance = sensor.getSample().getDistance();
                sum += distance;
                count++;
            }
        }

        if (count == 0) {
            System.out.println("Keine Sensoren verfügbar, die Distanz messen können.");
            return -1;
        }

        double averageDistance = sum / count;
        System.out.printf("Durchschnittliche Entfernung: %.2f\n", averageDistance);
        return averageDistance;
    }

    @Override
    public String toString() {
        StringBuilder deviceInfo = new StringBuilder("Devices: ");
        deviceInfo.append(" Robot{ Version = ' ").append(version).append(" ' [Devices: ");
        for (Device device : devices) {
            deviceInfo.append(device.toString()).append(", ");
        }
        deviceInfo.append("] [Battery: ").append(battery.toString()).append("]}");
        return deviceInfo.toString();
    }

    public void addDevice(Device device) {
        devices.add(device); // Gerät zur ArrayList hinzufügen
    }

    @Override
    public boolean sense() {
        double avgDistance = computeAverageDistance();
        if (avgDistance >= 0 && avgDistance < 5) {
            System.out.println("Achtung Hindernis!");
            return false;
        }
        return true;
    }

    @Override
    public boolean plan() {
        Random random = new Random();
        planDistance = random.nextDouble() * 5; // Zufälliger Wert zwischen 0 und 5
        return true;
    }

    @Override
    public boolean act() {
        if (battery.getBatteryLevel() <= 0) {
            System.out.println("Akku leer. Kann mich nicht bewegen.");
            return false;
        }

        double decreaseAmount = (planDistance > 0) ? planDistance : 4.2;
        battery.decreaseBatteryLevel(decreaseAmount); // Batterie wird reduziert

        Loesung10.trueDistance -= planDistance; // Reduziert die Entfernung
        System.out.printf("Planning: %.2f, Acting: %.2f, Remaining Battery: %.2f%%\n", planDistance, Loesung10.trueDistance, battery.getBatteryLevel());
        return true;
    }
}
