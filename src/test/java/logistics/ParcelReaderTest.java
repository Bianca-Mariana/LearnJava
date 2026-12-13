package logistics;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ParcelReaderTest {

    @Test
    public void readsAllParcelsFromFile() throws IOException {
        ParcelReader reader = new ParcelReader();
        List<Parcel> parcels = reader.readParcels("packages.txt");
        assertEquals(27, parcels.size());
    }

    @Test
    public void readsFirstParcelCorrectly() throws IOException {
        ParcelReader reader = new ParcelReader();
        Parcel first = reader.readParcels("packages.txt").get(0);
        assertEquals("Apahida", first.getLocation());
        assertEquals(15, first.getDistance());
        assertEquals(100, first.getValue());
        assertEquals(LocalDate.of(2017, 9, 1), first.getDate());
    }

    @Test
    public void throwsExceptionWhenFileIsMissing() {
        ParcelReader reader = new ParcelReader();
        assertThrows(IOException.class, () -> reader.readParcels("missing.txt"));
    }
}
