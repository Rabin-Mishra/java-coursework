import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

// UDP client: java UdpClient "Hello UDP"
public class UdpClient {
    public static void main(String[] args) throws Exception {
        String message = args.length > 0 ? args[0] : "Hello UDP";
        try (DatagramSocket socket = new DatagramSocket()) {
            byte[] data = message.getBytes();
            InetAddress server = InetAddress.getByName("localhost");
            socket.send(new DatagramPacket(data, data.length, server, 6000));

            byte[] buffer = new byte[1024];
            DatagramPacket reply = new DatagramPacket(buffer, buffer.length);
            socket.setSoTimeout(3000);                                // UDP can lose packets
            socket.receive(reply);
            System.out.println("Server replied: "
                    + new String(reply.getData(), 0, reply.getLength()));
        }
    }
}
