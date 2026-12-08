package festival;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FestivalStatisticsThreadTest {

    private FestivalGate gate;
    private FestivalStatisticsThread statisticsThread;

    @BeforeEach
    void setUp() {
        gate = new FestivalGate();
        statisticsThread = new FestivalStatisticsThread(gate);
    }

    @Test
    void countsAreZeroAtStart() {
        assertEquals(0, statisticsThread.getTotalCount());
        for (TicketType ticketType : TicketType.values()) {
            assertEquals(0, statisticsThread.getCount(ticketType));
        }
    }

    @Test
    void readNewDataCountsEveryTicketType() {
        gate.addTicket(TicketType.FULL);
        gate.addTicket(TicketType.FULL);
        gate.addTicket(TicketType.FULL_VIP);
        gate.addTicket(TicketType.FREE_PASS);
        gate.addTicket(TicketType.ONE_DAY);
        gate.addTicket(TicketType.ONE_DAY);
        gate.addTicket(TicketType.ONE_DAY);

        statisticsThread.readNewData();

        assertEquals(7, statisticsThread.getTotalCount());
        assertEquals(2, statisticsThread.getCount(TicketType.FULL));
        assertEquals(1, statisticsThread.getCount(TicketType.FULL_VIP));
        assertEquals(1, statisticsThread.getCount(TicketType.FREE_PASS));
        assertEquals(3, statisticsThread.getCount(TicketType.ONE_DAY));
        assertEquals(0, statisticsThread.getCount(TicketType.ONE_DAY_VIP));
    }

    @Test
    void readNewDataEmptiesTheGate() {
        gate.addTicket(TicketType.FULL);

        statisticsThread.readNewData();

        assertTrue(gate.isEmpty());
    }

    @Test
    void readNewDataAddsToPreviousCounts() {
        gate.addTicket(TicketType.FULL);
        gate.addTicket(TicketType.ONE_DAY_VIP);
        statisticsThread.readNewData();

        gate.addTicket(TicketType.FULL);
        statisticsThread.readNewData();

        assertEquals(3, statisticsThread.getTotalCount());
        assertEquals(2, statisticsThread.getCount(TicketType.FULL));
        assertEquals(1, statisticsThread.getCount(TicketType.ONE_DAY_VIP));
    }

    @Test
    void statisticsThreadStopsWhenInterrupted() throws InterruptedException {
        statisticsThread.start();

        statisticsThread.interrupt();
        statisticsThread.join(1000);

        assertFalse(statisticsThread.isAlive());
    }
}
