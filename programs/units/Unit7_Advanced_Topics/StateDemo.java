// Watch a thread move through its life-cycle states
public class StateDemo {
    public static void main(String[] args) throws Exception {
        Object lock = new Object();
        Thread t = new Thread(() -> {
            try {
                Thread.sleep(500);                     // TIMED_WAITING
                synchronized (lock) {
                    lock.wait();                       // WAITING
                }
            } catch (InterruptedException e) { }
        });
        System.out.println("1 " + t.getState());       // NEW
        t.start();
        System.out.println("2 " + t.getState());       // RUNNABLE
        Thread.sleep(100);
        System.out.println("3 " + t.getState());       // TIMED_WAITING
        Thread.sleep(700);
        System.out.println("4 " + t.getState());       // WAITING
        synchronized (lock) {
            Thread blocker = new Thread(() -> { synchronized (lock) { } });
            blocker.start();
            Thread.sleep(100);
            System.out.println("  (another thread trying to enter: " + blocker.getState() + ")");
            lock.notify();                             // wake t up
        }
        t.join();
        System.out.println("5 " + t.getState());       // TERMINATED
    }
}
