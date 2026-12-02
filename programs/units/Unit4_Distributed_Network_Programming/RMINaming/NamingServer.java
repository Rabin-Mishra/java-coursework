import java.rmi.Naming;

// Server using java.rmi.Naming + an rmi:// URL; the registry runs as a separate program
public class NamingServer {
    public static void main(String[] args) throws Exception {
        Naming.rebind("rmi://localhost:1099/OddEvenService", new OddEvenImpl());
        System.out.println("Bound in the external rmiregistry");
    }
}
