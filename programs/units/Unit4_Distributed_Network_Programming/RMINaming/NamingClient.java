import java.rmi.*;

public class NamingClient {
    public static void main(String[] args) throws Exception {
        for (String name : Naming.list("rmi://localhost:1099"))      // what is registered?
            System.out.println("Registry contains: " + name);
        OddEven stub = (OddEven) Naming.lookup("rmi://localhost:1099/OddEvenService");
        System.out.println(stub.check(15));
        try {
            Naming.lookup("rmi://localhost:1099/EvenOddService");     // wrong name
        } catch (NotBoundException e) {
            System.out.println("NotBoundException: " + e.getMessage());
        }
    }
}
