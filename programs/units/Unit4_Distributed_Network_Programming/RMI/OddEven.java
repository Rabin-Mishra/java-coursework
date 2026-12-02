import java.rmi.*;

// 1. Remote interface: what the client may call
public interface OddEven extends Remote {
    String check(int n) throws RemoteException;
}
