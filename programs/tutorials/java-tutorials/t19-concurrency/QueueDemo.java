import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

// Producer-consumer with a BlockingQueue (a concurrent data structure)
public class QueueDemo {
    public static void main(String[] args) throws InterruptedException {
        BlockingQueue<String> queue = new ArrayBlockingQueue<>(2);   // holds at most 2 items

        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) {
                    String order = "order-" + i;
                    System.out.println("Produced " + order);
                    queue.put(order);                       // waits if the queue is full
                }
                queue.put("DONE");                          // signal the end
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        Thread consumer = new Thread(() -> {
            try {
                String item;
                while (!(item = queue.take()).equals("DONE")) {   // waits if the queue is empty
                    System.out.println("        Consumed " + item);
                    Thread.sleep(150);                      // slow consumer
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        producer.start();
        consumer.start();
        producer.join();
        consumer.join();
        System.out.println("All orders processed");
    }
}
