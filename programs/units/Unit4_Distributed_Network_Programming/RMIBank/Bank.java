import java.rmi.*;

// Lab 6: remote bank account shared by many clients
public interface Bank extends Remote {
    double deposit(String who, double amt) throws RemoteException;
    double withdraw(String who, double amt) throws RemoteException;
    double balance() throws RemoteException;
}
