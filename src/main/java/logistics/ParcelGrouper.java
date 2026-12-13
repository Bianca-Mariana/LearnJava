package logistics;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ParcelGrouper {
    public List<ParcelGroup> groupParcels(List<Parcel> parcels) {
        Map<String, ParcelGroup> groups = new LinkedHashMap<>();

        for (Parcel parcel : parcels) {
            String key = parcel.getLocation() + "_" + parcel.getDate();
            ParcelGroup group = groups.get(key);

            if (group == null) {
                group = new ParcelGroup(parcel.getLocation(), parcel.getDate(), parcel.getDistance());
                groups.put(key, group);
            }
            group.addParcel(parcel);
        }
        return new ArrayList<>(groups.values());
    }
}
