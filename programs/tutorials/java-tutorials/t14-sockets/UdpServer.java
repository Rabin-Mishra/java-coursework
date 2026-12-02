import java.net.DatagramPacket;
import java.net.DatagramSocket;

// UDP server: no connection, just packets. Replies with the message length.
public class UdpServer {
    public static void main(String[] args) throws Exception {
        try (DatagramSocket socket = new DatagramSocket(6000)) {
            System.out.println("UDP server listening on port 6000 ...");
            byte[] buffer = new byte[1024];
            while (true) {
                DatagramPacket request = new DatagramPacket(buffer, buffer.length);
                socket.receive(request);                              // wait for a packet
                String text = new String(request.getData(), 0, request.getLength());
                System.out.println("Got \"" + text + "\" from "
                        + request.getAddress().getHostAddress());

                byte[] reply = ("Length = " + text.length()).getBytes();
                socket.send(new DatagramPacket(reply, reply.length,
                        request.getAddress(), request.getPort()));    // reply to the sender
            }
        }
    }
}
