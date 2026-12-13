package logistics;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ParcelReader {

    public List<Parcel> readParcels(String fileName) throws IOException {
        List<Parcel> parcels = new ArrayList<>();

        InputStream input = ParcelReader.class.getClassLoader().getResourceAsStream(fileName);
        if (input == null) {
            throw new IOException("File not found: " + fileName);
        }

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(input))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.isBlank()) {
                    continue;
                }
                String[] parts = line.split(",");
                String location = parts[0];
                int distance = Integer.parseInt(parts[1]);
                int value = Integer.parseInt(parts[2]);
                LocalDate date = LocalDate.parse(parts[3]);
                parcels.add(new Parcel(location, distance, value, date));
            }
        }

        return parcels;
    }
}
