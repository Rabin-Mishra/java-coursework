// NO protection: two threads can both pass the check before either one subtracts
public class UnsafeCounter extends TicketCounter {
    public UnsafeCounter(int seats) { super(seats); }

    @Override
    public boolean book(int seats) {
        return checkAndBook(seats);
    }
}
