package festival;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Main {

    public static void main(String[] args) throws InterruptedException {
        FestivalGate gate = new FestivalGate();
        FestivalStatisticsThread statisticsThread = new FestivalStatisticsThread(gate);
        statisticsThread.start();

        System.out.println("The festival gate is open!");
        System.out.println();

        Random random = new Random();
        TicketType[] allTypes = TicketType.values();
        int extraPeople = random.nextInt(101);
        int numberOfPeople = 100 + extraPeople;
        List<FestivalAttendeeThread> attendees = new ArrayList<>();

        for (int i = 0; i < numberOfPeople; i++) {
            int index = random.nextInt(allTypes.length);
            TicketType ticketType = allTypes[index];
            FestivalAttendeeThread attendee = new FestivalAttendeeThread(ticketType, gate);
            attendees.add(attendee);
            attendee.start();
            Thread.sleep(random.nextInt(100));
        }

        for (FestivalAttendeeThread attendee : attendees) {
            attendee.join();
        }

        statisticsThread.interrupt();
        statisticsThread.join();

        if (!gate.isEmpty()) {
            statisticsThread.readNewData();
            statisticsThread.printStatistics();
        }

        System.out.println("Everybody is inside, the gate is closed.");
    }
}
