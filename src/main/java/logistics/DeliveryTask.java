package logistics;

public class DeliveryTask implements Runnable {
    private ParcelGroup group;
    public DeliveryTask(ParcelGroup group) {
        this.group = group;
    }
    @Override
    public void run() {
        System.out.println("Delivering for: " + group.getLocation() + " and date " + group.getDate()
                + " in " + group.getDistance() + " seconds");
        try {
            Thread.sleep(group.getDistance() * 1000L);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
