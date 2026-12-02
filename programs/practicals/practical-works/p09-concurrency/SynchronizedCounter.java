// synchronized: only ONE thread at a time may run book() on this object
public class SynchronizedCounter extends TicketCounter {
    public SynchronizedCounter(int seats) { super(seats); }

    @Override
    public synchronized boolean book(int seats) {
        return checkAndBook(seats);
    }

    @Override
    public synchronized String report() {          // reads must be synchronized too
        return super.report();
    }
}
