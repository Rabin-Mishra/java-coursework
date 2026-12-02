import java.util.concurrent.locks.ReentrantLock;

// ReentrantLock: like synchronized, but explicit and with extra features (fairness, tryLock)
public class LockCounter extends TicketCounter {
    // true = fair (first come, first served)
    private final ReentrantLock lock = new ReentrantLock(true);

    public LockCounter(int seats) { super(seats); }

    @Override
    public boolean book(int seats) {
        lock.lock();
        try {
            return checkAndBook(seats);
        } finally {
            lock.unlock();                         // ALWAYS unlock in finally
        }
    }

    @Override
    public String report() {
        lock.lock();
        try {
            return super.report();
        } finally {
            lock.unlock();
        }
    }
}
