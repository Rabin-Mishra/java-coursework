import java.rmi.registry.*;

public class BankServer {
    public static void main(String[] args) throws Exception {
        LocateRegistry.createRegistry(1099).rebind("CosmosBank", new BankImpl());
        System.out.println("Bank server ready");
    }
}
