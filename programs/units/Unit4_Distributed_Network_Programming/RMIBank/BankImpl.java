import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class BankImpl extends UnicastRemoteObject implements Bank {
    private double balance = 1000;
    public BankImpl() throws RemoteException { }

    // synchronized: two clients may call at the same moment (each call runs on its own thread)
    public synchronized double deposit(String who, double amt) throws RemoteException {
        balance += amt;
        System.out.println(who + " deposited " + amt + " -> balance " + balance);
        return balance;
    }
    public synchronized double withdraw(String who, double amt) throws RemoteException {
        if (amt > balance) throw new RemoteException("Insufficient balance for " + who);
        balance -= amt;
        System.out.println(who + " withdrew " + amt + " -> balance " + balance);
        return balance;
    }
    public synchronized double balance() { return balance; }
}
