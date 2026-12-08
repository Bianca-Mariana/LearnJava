package festival;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FestivalAttendeeThreadTest {

    @Test
    void getTicketTypeReturnsTheTicketFromConstructor() {
        FestivalAttendeeThread attendee = new FestivalAttendeeThread(TicketType.FULL_VIP, new FestivalGate());

        assertEquals(TicketType.FULL_VIP, attendee.getTicketType());
    }

    @Test
    void attendeeAddsTicketToGate() throws InterruptedException {
        FestivalGate gate = new FestivalGate();
        FestivalAttendeeThread attendee = new FestivalAttendeeThread(TicketType.FREE_PASS, gate);

        attendee.start();
        attendee.join();

        assertEquals(List.of(TicketType.FREE_PASS), gate.takeAllTickets());
    }

    @Test
    void interruptedAttendeeDoesNotEnter() throws InterruptedException {
        FestivalGate gate = new FestivalGate();
        FestivalAttendeeThread attendee = new FestivalAttendeeThread(TicketType.ONE_DAY, gate);

        attendee.start();
        attendee.interrupt();
        attendee.join();

        assertTrue(gate.isEmpty());
    }
}
