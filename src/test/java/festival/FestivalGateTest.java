package festival;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FestivalGateTest {

    private FestivalGate gate;

    @BeforeEach
    void setUp() {
        gate = new FestivalGate();
    }

    @Test
    void newGateIsEmpty() {
        assertTrue(gate.isEmpty());
    }

    @Test
    void addTicketMakesGateNotEmpty() {
        gate.addTicket(TicketType.FULL);

        assertFalse(gate.isEmpty());
    }

    @Test
    void takeAllTicketsReturnsTicketsInOrder() {
        gate.addTicket(TicketType.FULL);
        gate.addTicket(TicketType.ONE_DAY);
        gate.addTicket(TicketType.FREE_PASS);

        List<TicketType> tickets = gate.takeAllTickets();

        assertEquals(List.of(TicketType.FULL, TicketType.ONE_DAY, TicketType.FREE_PASS), tickets);
    }

    @Test
    void takeAllTicketsEmptiesTheGate() {
        gate.addTicket(TicketType.FULL_VIP);

        gate.takeAllTickets();

        assertTrue(gate.isEmpty());
        assertTrue(gate.takeAllTickets().isEmpty());
    }

    @Test
    void manyAttendeesAtTheSameTimeLoseNoTicket() throws InterruptedException {
        List<FestivalAttendeeThread> attendees = new ArrayList<>();
        for (int i = 0; i < 200; i++) {
            FestivalAttendeeThread attendee = new FestivalAttendeeThread(TicketType.ONE_DAY_VIP, gate);
            attendees.add(attendee);
            attendee.start();
        }
        for (FestivalAttendeeThread attendee : attendees) {
            attendee.join();
        }

        assertEquals(200, gate.takeAllTickets().size());
    }
}
