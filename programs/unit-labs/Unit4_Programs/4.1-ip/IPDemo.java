import java.net.*;

public class IPDemo {
    public static void main(String[] args) throws Exception {
        InetAddress local = InetAddress.getLocalHost();
        System.out.println("Host name : " + local.getHostName());
        System.out.println("Host IP   : " + local.getHostAddress());

        InetAddress pu = InetAddress.getByName("pu.edu.np");
        System.out.println("PU IP     : " + pu.getHostAddress());

        for (InetAddress a : InetAddress.getAllByName("google.com"))
            System.out.println("google.com: " + a.getHostAddress());

        InetAddress lo = InetAddress.getLoopbackAddress();
        System.out.println("Loopback  : " + lo);
        System.out.println("Reachable : " + lo.isReachable(1000));
    }
}
