// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Loesung10 {
    public static double trueDistance = 25.0;

    public static void main(String[] args) {
        Robot r2d2  = new Robot("v01");

        Device ultrasonic = new UltrasonicSensor();

        r2d2.addDevice(ultrasonic);

        System.out.println(ultrasonic.equals(ultrasonic));
        System.out.println(ultrasonic.equals(null));
        ((UltrasonicSensor) ultrasonic).getSample();
        ultrasonic.powerOn();

        System.out.println(r2d2.toString());

        ControlUnit brain = new ControlUnit("v01", r2d2);

        brain.execute();
    }
}