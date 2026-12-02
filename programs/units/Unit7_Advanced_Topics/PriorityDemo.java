// Thread priorities 1 (MIN) .. 5 (NORM) .. 10 (MAX)
public class PriorityDemo {
    public static void main(String[] args) throws InterruptedException {
        Runnable job = () -> {
            long sum = 0;
            for (int i = 0; i < 50_000_000; i++) sum += i;     // busy work
            Thread me = Thread.currentThread();
            System.out.println(me.getName() + " (priority "
                               + me.getPriority() + ") finished");
        };
        Thread low  = new Thread(job, "low");
        Thread norm = new Thread(job, "normal");
        Thread high = new Thread(job, "high");
        low.setPriority(Thread.MIN_PRIORITY);      // 1
        norm.setPriority(Thread.NORM_PRIORITY);    // 5 (default)
        high.setPriority(Thread.MAX_PRIORITY);     // 10

        low.start(); norm.start(); high.start();
        low.join();  norm.join();  high.join();
        System.out.println("main has priority "
                           + Thread.currentThread().getPriority());
        try {
            high.setPriority(11);                  // outside 1..10
        } catch (IllegalArgumentException e) {
            System.out.println("setPriority(11) -> " + e.getClass().getSimpleName());
        }
    }
}
