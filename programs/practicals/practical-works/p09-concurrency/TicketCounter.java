// Shared state for a cinema hall. Subclasses decide HOW booking is protected.
public abstract class TicketCounter {
    protected int available;
    protected int sold;

    protected TicketCounter(int seats) {
        this.available = seats;
    }

    // returns true if the seats were booked
    public abstract boolean book(int seats);

    // the "critical section": check, then act. Must not be interrupted half-way.
    protected boolean checkAndBook(int seats) {
        if (available >= seats) {                 // 1. check
            pause();                              //    (talking to the payment gateway ...)
            available -= seats;                   // 2. act
            sold += seats;
            return true;
        }
        return false;
    }

    private static void pause() {
        try {
            Thread.sleep(1);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public String report() {
        return String.format("sold %3d, left %3d", sold, available);
    }
}
