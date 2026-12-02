import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;

public class BankClient {
    public static void main(String[] args) throws Exception {
        String who = args[0];
        Bank bank = (Bank) LocateRegistry.getRegistry("localhost", 1099).lookup("CosmosBank");
        System.out.println(who + " sees balance " + bank.balance());
        System.out.println("after deposit : " + bank.deposit(who, Double.parseDouble(args[1])));
        try {
            System.out.println("after withdraw: " + bank.withdraw(who, Double.parseDouble(args[2])));
        } catch (RemoteException e) {
            System.out.println("Refused: " + e.getMessage());
        }
    }
}
