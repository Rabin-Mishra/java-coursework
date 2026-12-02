import java.lang.management.*;

// Two threads take two locks in OPPOSITE order -> deadlock
public class DeadlockDemo {
    static final Object lockA = new Object(), lockB = new Object();

    static void pause() { try { Thread.sleep(100); } catch (InterruptedException e) { } }

    public static void main(String[] args) throws Exception {
        Thread t1 = new Thread(() -> {
            synchronized (lockA) { System.out.println("T1 holds A, wants B"); pause();
                synchronized (lockB) { System.out.println("T1 got B"); } }
        }, "T1");
        Thread t2 = new Thread(() -> {
            synchronized (lockB) { System.out.println("T2 holds B, wants A"); pause();
                synchronized (lockA) { System.out.println("T2 got A"); } }
        }, "T2");
        t1.setDaemon(true); t2.setDaemon(true);          // let the JVM exit anyway
        t1.start(); t2.start();
        Thread.sleep(1000);

        ThreadMXBean mx = ManagementFactory.getThreadMXBean();   // ask the JVM
        long[] ids = mx.findDeadlockedThreads();
        System.out.println("deadlocked threads: " + (ids == null ? 0 : ids.length));
        System.out.println("T1 state: " + t1.getState() + ", T2 state: " + t2.getState());
    }
}
