import HelloApp.*;
import org.omg.CORBA.ORB;
import org.omg.CosNaming.*;
import org.omg.PortableServer.*;

class HelloImpl extends HelloPOA {         // servant
    private ORB orb;
    HelloImpl(ORB orb) { this.orb = orb; }
    public String sayHello(String name) {
        System.out.println("sayHello(\"" + name + "\") called");
        return "Namaste, " + name + " - from CORBA!";
    }
    public void shutdown() { orb.shutdown(false); }
}

public class HelloServer {
    public static void main(String[] args) throws Exception {
        ORB orb = ORB.init(args, null);  // 1. ORB
        POA root = POAHelper.narrow(
            orb.resolve_initial_references("RootPOA"));
        root.the_POAManager().activate();  // 2. POA
        HelloImpl impl = new HelloImpl(orb);  // 3. servant
        Hello ref = HelloHelper.narrow(
            root.servant_to_reference(impl));
        NamingContextExt ns = NamingContextExtHelper.narrow(
            orb.resolve_initial_references("NameService"));
        ns.rebind(ns.to_name("Hello"), ref);  // 4. publish
        System.out.println("HelloServer ready...");
        orb.run();  // 5. wait
    }
}
