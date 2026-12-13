package logistics;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ParcelGroup {
    private static final int PRICE_PER_KM = 1;

    private String location;
    private LocalDate date;
    private int distance;
    private List<Parcel> parcels = new ArrayList<>();

    public ParcelGroup(String location, LocalDate date, int distance) {
        this.location = location;
        this.date = date;
        this.distance = distance;
    }
    public void addParcel(Parcel parcel) {
        parcels.add(parcel);
    }
    public int getTotalValue() {
        int total = 0;
        for (Parcel parcel : parcels) {
            total = total + parcel.getValue();
        }
        return total;
    }

    public int getRevenue() {
        int revenue = 0;
        for (Parcel parcel : parcels) {
            revenue = revenue + parcel.getDistance() * PRICE_PER_KM;
        }
        return revenue;
    }

    public String getLocation() {
        return location;
    }

    public LocalDate getDate() {
        return date;
    }

    public int getDistance() {
        return distance;
    }

    public List<Parcel> getParcels() {
        return parcels;
    }
}
