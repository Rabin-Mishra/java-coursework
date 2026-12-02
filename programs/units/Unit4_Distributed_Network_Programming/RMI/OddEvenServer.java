import java.rmi.registry.*;

// 3. Server: create registry and bind the remote object
public class OddEvenServer {
    public static void main(String[] args) throws Exception {
        Registry reg = LocateRegistry.createRegistry(1099);
        reg.rebind("OddEvenService", new OddEvenImpl());
        System.out.println("RMI server ready on port 1099...");
    }
}
