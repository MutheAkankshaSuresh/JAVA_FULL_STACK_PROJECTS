package thread;

public class TicketCounter {

    private int availableSeats = 2;

    public synchronized void bookTicket(String passengerName) {
        if (availableSeats > 0) {
            System.out.println(passengerName + " is booking ticket...");
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }
            availableSeats--;
            System.out.println("Ticket booked for " + passengerName + " | Seats left: " + availableSeats);
        } else {
            System.out.println("No seats available for " + passengerName);
        }
    }
}
