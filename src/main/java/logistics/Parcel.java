package logistics;
import java.time.LocalDate;

public class Parcel {
    private String location;
    private int distance;
    private int value;
    private LocalDate date;

    public Parcel(String location, int distance, int value, LocalDate date) {
        this.location = location;
        this.distance = distance;
        this.value = value;
        this.date = date;
    }

    public String getLocation() {
        return location;
    }

    public int getDistance() {
        return distance;
    }

    public int getValue() {
        return value;
    }

    public LocalDate getDate() {
        return date;
    }
    @Override
    public String toString() {
        return location + ", " + distance + " km, " + value + " lei, " + date;
    }
}
