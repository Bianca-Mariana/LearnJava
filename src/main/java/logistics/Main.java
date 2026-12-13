package logistics;

import java.io.IOException;
import java.util.List;

public class Main {

    public static void main(String[] args) throws IOException, InterruptedException {
        ParcelReader reader = new ParcelReader();
        List<Parcel> parcels = reader.readParcels("packages.txt");

        ParcelGrouper grouper = new ParcelGrouper();
        List<ParcelGroup> groups = grouper.groupParcels(parcels);

        DeliveryService deliveryService = new DeliveryService();
        deliveryService.deliverAll(groups);

        int totalValue = 0;
        int totalRevenue = 0;
        for (ParcelGroup group : groups) {
            totalValue = totalValue + group.getTotalValue();
            totalRevenue = totalRevenue + group.getRevenue();
        }

        System.out.println("Total value of all delivered packages: " + totalValue);
        System.out.println("Total revenue for all groups delivered: " + totalRevenue);
    }
}
