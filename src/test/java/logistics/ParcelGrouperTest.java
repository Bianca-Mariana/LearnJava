package logistics;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ParcelGrouperTest {

    @Test
    public void groupsByLocationAndDate() {
        LocalDate day1 = LocalDate.of(2017, 9, 1);
        LocalDate day2 = LocalDate.of(2017, 9, 2);
        List<Parcel> parcels = new ArrayList<>();
        parcels.add(new Parcel("Apahida", 15, 100, day1));
        parcels.add(new Parcel("Apahida", 15, 150, day1));
        parcels.add(new Parcel("Apahida", 15, 200, day2));
        parcels.add(new Parcel("Turda", 29, 120, day1));
        ParcelGrouper grouper = new ParcelGrouper();
        List<ParcelGroup> groups = grouper.groupParcels(parcels);
        assertEquals(3, groups.size());
        assertEquals(2, groups.get(0).getParcels().size());
        assertEquals(1, groups.get(1).getParcels().size());
        assertEquals(1, groups.get(2).getParcels().size());
    }

    @Test
    public void createsNineGroupsFromFile() throws IOException {
        List<Parcel> parcels = new ParcelReader().readParcels("packages.txt");
        List<ParcelGroup> groups = new ParcelGrouper().groupParcels(parcels);
        assertEquals(9, groups.size());
    }

    @Test
    public void calculatesTotalsForAllGroups() throws IOException {
        List<Parcel> parcels = new ParcelReader().readParcels("packages.txt");
        List<ParcelGroup> groups = new ParcelGrouper().groupParcels(parcels);

        int totalValue = 0;
        int totalRevenue = 0;
        for (ParcelGroup group : groups) {
            totalValue = totalValue + group.getTotalValue();
            totalRevenue = totalRevenue + group.getRevenue();
        }

        assertEquals(7481, totalValue);
        assertEquals(459, totalRevenue);
    }
}
