import java.net.*;

public class UDPClient {
    public static void main(String[] args) throws Exception {
        var socket = new DatagramSocket();      // any free port
        var server = InetAddress.getByName("localhost");

        byte[] data = "hello pokhara".getBytes();
        socket.send(new DatagramPacket(data, data.length,
                                       server, 7000));

        byte[] buf = new byte[1024];
        var reply = new DatagramPacket(buf, buf.length);
        socket.setSoTimeout(3000);       // UDP may lose packets
        socket.receive(reply);
        System.out.println("Reply: " + new String(
                reply.getData(), 0, reply.getLength()));
        socket.close();
    }
}
