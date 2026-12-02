// Three ways to create a thread
class CountThread extends Thread {                  // 1. extend Thread
    @Override
    public void run() {
        for (int i = 1; i <= 3; i++)
            System.out.println(getName() + " count " + i);
    }
}

class Greeter implements Runnable {                 // 2. implement Runnable
    @Override
    public void run() {
        String me = Thread.currentThread().getName();
        for (int i = 1; i <= 3; i++)
            System.out.println(me + " hello " + i);
    }
}

public class ThreadDemo {
    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new CountThread();
        Thread t2 = new Thread(new Greeter(), "greeter");
        Thread t3 = new Thread(() -> {               // 3. lambda Runnable
            for (int i = 1; i <= 3; i++)
                System.out.println("lambda tick " + i);
        });
        t1.start(); t2.start(); t3.start();          // run concurrently
        t1.join();  t2.join();  t3.join();           // wait for all three
        System.out.println("main done");
    }
}
