package festival;

import java.util.List;

public class FestivalStatisticsThread extends Thread {

    private final FestivalGate gate;
    private int totalCount;
    private int fullCount;
    private int fullVipCount;
    private int freePassCount;
    private int oneDayCount;
    private int oneDayVipCount;

    public FestivalStatisticsThread(FestivalGate gate) {
        this.gate = gate;
    }

    @Override
    public void run() {
        while (!isInterrupted()) {
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                return;
            }
            if (!gate.isEmpty()) {
                readNewData();
                printStatistics();
            }
        }
    }

    public void readNewData() {
        List<TicketType> newTickets = gate.takeAllTickets();
        for (TicketType ticketType : newTickets) {
            totalCount = totalCount + 1;
            switch (ticketType) {
                case FULL:
                    fullCount++;
                    break;
                case FULL_VIP:
                    fullVipCount++;
                    break;
                case FREE_PASS:
                    freePassCount++;
                    break;
                case ONE_DAY:
                    oneDayCount++;
                    break;
                case ONE_DAY_VIP:
                    oneDayVipCount++;
                    break;
            }
        }
    }

    public void printStatistics() {
        System.out.println(totalCount + " people entered");
        System.out.println(fullCount + " people have full tickets");
        System.out.println(freePassCount + " have free passes");
        System.out.println(fullVipCount + " have full VIP passes");
        System.out.println(oneDayCount + " have one-day passes");
        System.out.println(oneDayVipCount + " have one-day VIP passes");
        System.out.println();
    }

    public int getTotalCount() {
        return totalCount;

    }

    public int getCount(TicketType ticketType) {
        switch (ticketType) {
            case FULL:
                return fullCount;
            case FULL_VIP:
                return fullVipCount;
            case FREE_PASS:
                return freePassCount;
            case ONE_DAY:
                return oneDayCount;
            case ONE_DAY_VIP:
                return oneDayVipCount;
            default:
                return 0;
        }
    }
}
