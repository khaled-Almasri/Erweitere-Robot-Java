import java.util.Random;

public class InfraredSensor extends Device implements DistanceSensor {

    @Override
    public void powerOn() {
        this.powerOn = true;
    }

    @Override
    public void powerOff() {
        this.powerOn = false;
    }

    @Override
    public DataSample getSample() {
        if (!powerOn) {
            System.out.println("Der Sensor ist ausgeschaltet!");
            return new DataSample(-1); // Gibt -1 zurück, wenn der Sensor aus ist
        }

        double trueDistance = Loesung10.trueDistance; // Verwendet vorhandene Logik
        Random random = new Random();
        double noise = -0.5 + (0.5 - (-0.5)) * random.nextDouble();
        return new DataSample(trueDistance + noise);
    }
}
