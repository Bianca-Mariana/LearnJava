package festival;

public class FestivalAttendeeThread extends Thread {

    private final TicketType ticketType;
    private final FestivalGate gate;

    public FestivalAttendeeThread(TicketType ticketType, FestivalGate gate) {
        this.ticketType = ticketType;
        this.gate = gate;
    }

    public TicketType getTicketType() {
        return ticketType;
    }

    @Override
    public void run() {
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            return;
        }
        gate.addTicket(ticketType);
    }
}
