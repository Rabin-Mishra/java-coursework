import HelloApp.*;
import org.omg.CORBA.ORB;
import org.omg.CosNaming.*;

public class HelloClient {
    public static void main(String[] args) throws Exception {
        ORB orb = ORB.init(args, null);  // 1. ORB
        NamingContextExt ns = NamingContextExtHelper.narrow(
            orb.resolve_initial_references("NameService"));

        Hello hello = HelloHelper.narrow(  // 2. find
            ns.resolve_str("Hello"));

        System.out.println(hello.sayHello("Cosmos"));  // 3. call
    }
}
