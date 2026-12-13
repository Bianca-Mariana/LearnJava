package logistics;
import java.util.ArrayList;
import java.util.List;

public class DeliveryService {
    public void deliverAll(List<ParcelGroup> groups) throws InterruptedException {
        List<Thread> threads = new ArrayList<>();

        for (ParcelGroup group : groups) {
            Thread thread = new Thread(new DeliveryTask(group));
            threads.add(thread);
            thread.start();
        }
        for (Thread thread : threads) {
            thread.join();
        }
    }
}
