import java.util.LinkedList;

// Shared buffer: threads talk with wait() / notifyAll()
class Buffer {
    private final LinkedList<Integer> items = new LinkedList<>();
    private final int capacity = 2;

    synchronized void put(int x) throws InterruptedException {
        while (items.size() == capacity) wait();   // full -> wait
        items.add(x);
        System.out.println("Produced " + x + "   buffer " + items);
        notifyAll();                               // wake consumer
    }

    synchronized int take() throws InterruptedException {
        while (items.isEmpty()) wait();            // empty -> wait
        int x = items.removeFirst();
        System.out.println("Consumed " + x + "   buffer " + items);
        notifyAll();                               // wake producer
        return x;
    }
}

public class ProducerConsumer {
    public static void main(String[] args) throws InterruptedException {
        Buffer buf = new Buffer();
        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) buf.put(i);
            } catch (InterruptedException e) { }
        });
        Thread consumer = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) {
                    buf.take();
                    Thread.sleep(100);             // slow consumer
                }
            } catch (InterruptedException e) { }
        });
        producer.start();  consumer.start();
        producer.join();   consumer.join();
        System.out.println("Done");
    }
}
