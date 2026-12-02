// PU exam version: synchronized METHOD and synchronized BLOCK
class Account {
    private int balance = 0;

    public synchronized void deposit(int amt) {      // synchronized method
        balance += amt;
    }

    public void withdraw(int amt) {
        synchronized (this) {                        // synchronized block
            balance -= amt;
        }
    }
    public int getBalance() { return balance; }
}

public class SyncDemo {
    public static void main(String[] args) throws InterruptedException {
        Account acc = new Account();
        Thread d = new Thread(() -> { for (int i = 0; i < 1000; i++) acc.deposit(10); });
        Thread w = new Thread(() -> { for (int i = 0; i < 1000; i++) acc.withdraw(5); });
        d.start(); w.start();
        d.join();  w.join();
        System.out.println("Final balance = " + acc.getBalance());   // 10000 - 5000
    }
}
