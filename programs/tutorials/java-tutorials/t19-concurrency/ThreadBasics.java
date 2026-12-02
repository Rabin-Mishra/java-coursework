// Creating threads, start(), sleep() and join()
public class ThreadBasics {
    public static void main(String[] args) throws InterruptedException {
        Runnable task = () -> {                           // the work a thread will do
            String me = Thread.currentThread().getName();
            for (int i = 1; i <= 3; i++) {
                System.out.println(me + " step " + i);
                try {
                    Thread.sleep(100);                    // pause 100 ms
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        };

        Thread a = new Thread(task, "Downloader");
        Thread b = new Thread(task, "Printer");
        a.start();                                        // start() -> new thread runs task
        b.start();
        a.join();                                         // main waits for both
        b.join();
        System.out.println("main: both threads finished");
    }
}
