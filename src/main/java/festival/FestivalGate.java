package festival;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class FestivalGate {

    private final Queue<TicketType> tickets = new LinkedList<>();

    public synchronized void addTicket(TicketType ticketType) {
        tickets.add(ticketType);
    }

    public synchronized boolean isEmpty() {
        if (tickets.size() == 0) {
            return true;
        } else {
            return false;
        }
    }

    public synchronized List<TicketType> takeAllTickets() {
        List<TicketType> result = new ArrayList<>();
        while (!tickets.isEmpty()) {
            TicketType ticket = tickets.poll();
            result.add(ticket);
        }
        return result;
    }
}
