import java.rmi.registry.*;
import java.util.Scanner;

// 4. Client: look up the stub and call the remote method
public class OddEvenClient {
    public static void main(String[] args) throws Exception {
        var reg = LocateRegistry.getRegistry("localhost", 1099);
        OddEven stub = (OddEven) reg.lookup("OddEvenService");
        System.out.print("Enter a number: ");
        int n = new Scanner(System.in).nextInt();
        System.out.println("Server says: " + stub.check(n));
        System.out.println("(stub class: " + stub.getClass().getSimpleName() + ")");
    }
}
