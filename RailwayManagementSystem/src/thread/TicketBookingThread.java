package thread;

public class TicketBookingThread extends Thread {

    private String passengerName;
    private static TicketCounter counter = new TicketCounter();

    public TicketBookingThread(String passengerName) {
        this.passengerName = passengerName;
    }

    @Override
    public void run() {
        counter.bookTicket(passengerName);
    }
}
