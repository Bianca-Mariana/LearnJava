package logistics;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ParcelGroupTest {

    @Test
    public void calculatesTotalValue() {
        LocalDate date = LocalDate.of(2017, 9, 1);
        ParcelGroup group = new ParcelGroup("Apahida", date, 15);
        group.addParcel(new Parcel("Apahida", 15, 100, date));
        group.addParcel(new Parcel("Apahida", 15, 150, date));
        group.addParcel(new Parcel("Apahida", 15, 199, date));
        assertEquals(449, group.getTotalValue());
    }

    @Test
    public void calculatesRevenue() {
        LocalDate date = LocalDate.of(2017, 9, 1);
        ParcelGroup group = new ParcelGroup("Apahida", date, 15);
        group.addParcel(new Parcel("Apahida", 15, 100, date));
        group.addParcel(new Parcel("Apahida", 15, 150, date));
        group.addParcel(new Parcel("Apahida", 15, 199, date));
        assertEquals(45, group.getRevenue());
    }

    @Test
    public void emptyGroupHasZeroValueAndRevenue() {
        ParcelGroup group = new ParcelGroup("Turda", LocalDate.of(2017, 9, 2), 29);
        assertEquals(0, group.getTotalValue());
        assertEquals(0, group.getRevenue());
    }
}
