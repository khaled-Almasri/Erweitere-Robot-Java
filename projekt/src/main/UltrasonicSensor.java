import java.util.Random;

public class UltrasonicSensor extends Device implements DistanceSensor {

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
            return new DataSample(-1);
        }

        double trueDistance = 5.0;
        Random random = new Random();
        double Rausch = -0.5 + (1) * random.nextDouble();
        return new DataSample(trueDistance + Rausch);

    }
}
