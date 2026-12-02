// Inter-thread communication with wait() and notify()
class Box {
    private int value;
    private boolean full = false;

    public synchronized void put(int v) throws InterruptedException {
        while (full) wait();             // box full -> producer waits
        value = v;
        full = true;
        System.out.println("Produced " + v);
        notify();                        // wake the consumer
    }

    public synchronized int take() throws InterruptedException {
        while (!full) wait();            // box empty -> consumer waits
        full = false;
        System.out.println("Consumed " + value);
        notify();                        // wake the producer
        return value;
    }
}

public class ProducerConsumer {
    public static void main(String[] args) {
        Box box = new Box();
        new Thread(() -> {
            try { for (int i = 1; i <= 5; i++) box.put(i); }
            catch (InterruptedException e) { }
        }, "producer").start();
        new Thread(() -> {
            try { for (int i = 1; i <= 5; i++) box.take(); }
            catch (InterruptedException e) { }
        }, "consumer").start();
    }
}
