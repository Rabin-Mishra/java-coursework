import java.net.*;

public class UDPServer {
    public static void main(String[] args) throws Exception {
        var socket = new DatagramSocket(7000);
        byte[] buf = new byte[1024];
        System.out.println("UDP server on port 7000...");
        while (true) {
            var req = new DatagramPacket(buf, buf.length);
            socket.receive(req);              // wait for packet
            String msg = new String(req.getData(), 0,
                                    req.getLength());
            System.out.println("Got '" + msg + "' from port "
                               + req.getPort());

            byte[] reply = msg.toUpperCase().getBytes();
            socket.send(new DatagramPacket(reply, reply.length,
                    req.getAddress(), req.getPort()));  // reply
        }
    }
}
