import java.time.Instant;

public class DataSample {
    private double distance;
    private Instant timeStamp;

    // Konstruktor
    public DataSample(double distance) {
        this.distance = distance;
        this.timeStamp = Instant.now(); // Aktuelle Zeit setzen
    }

    // Getter für distance
    public double getDistance() {
        return distance;
    }

    // Getter für timeStamp
    public Instant getTimeStamp() {
        return timeStamp;
    }
}
