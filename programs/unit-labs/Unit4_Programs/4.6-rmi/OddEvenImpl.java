import java.rmi.*;
import java.rmi.server.UnicastRemoteObject;

// 2. Implementation: the real object that lives on the server
public class OddEvenImpl extends UnicastRemoteObject
                         implements OddEven {
    public OddEvenImpl() throws RemoteException {
        super();                         // export the object
    }

    public String check(int n) throws RemoteException {
        System.out.println("Request received for " + n);
        return n + " is " + (n % 2 == 0 ? "EVEN" : "ODD");
    }
}
