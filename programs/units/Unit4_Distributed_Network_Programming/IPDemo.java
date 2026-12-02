import java.net.*;

public class IPDemo {
    static void lookup(String host) {
        try {
            for (InetAddress a : InetAddress.getAllByName(host))    // DNS lookup
                System.out.println(host + " -> " + a.getHostAddress());
        } catch (UnknownHostException e) {
            System.out.println(host + " -> UnknownHostException (no DNS / offline)");
        }
    }
    public static void main(String[] args) throws Exception {
        InetAddress local = InetAddress.getLocalHost();               // this machine
        System.out.println("Host name : " + local.getHostName());
        System.out.println("Host IP   : " + local.getHostAddress());

        InetAddress lo = InetAddress.getLoopbackAddress();            // 127.0.0.1
        System.out.println("Loopback  : " + lo);
        System.out.println("Reachable : " + lo.isReachable(1000));
        System.out.println("Is loopback? " + lo.isLoopbackAddress());

        InetAddress byIp = InetAddress.getByName("192.168.1.15");    // no DNS needed for a literal IP
        System.out.println("Site-local (private)? " + byIp.isSiteLocalAddress());
        byte[] b = byIp.getAddress();
        System.out.println("Raw bytes : " + (b[0] & 0xff) + "." + (b[1] & 0xff) + "." + (b[2] & 0xff) + "." + (b[3] & 0xff));

        lookup("localhost");
        lookup("pu.edu.np");                                          // needs internet
    }
}
