// start() makes a NEW thread; run() is just a normal method call
public class StartVsRun {
    public static void main(String[] args) {
        Runnable task = () -> System.out.println("task runs on: "
                                 + Thread.currentThread().getName());
        Thread t = new Thread(task, "worker");
        t.run();                           // NO new thread - runs on main
        t.start();                         // new thread "worker"
        try {
            t.start();                     // a thread can start only once
        } catch (IllegalThreadStateException e) {
            System.out.println("second start(): " + e);
        }
    }
}
