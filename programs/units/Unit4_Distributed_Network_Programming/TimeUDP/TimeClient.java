import java.net.*;

// Client with a 2-second timeout and up to 3 tries (UDP gives no guarantee)
public class TimeClient {
    public static void main(String[] args) throws Exception {
        String cmd = args.length > 0 ? args[0] : "TIME";
        try (DatagramSocket socket = new DatagramSocket()) {
            socket.setSoTimeout(2000);
            byte[] data = cmd.getBytes();
            DatagramPacket req = new DatagramPacket(data, data.length, InetAddress.getLoopbackAddress(), 9876);
            for (int attempt = 1; attempt <= 3; attempt++) {
                socket.send(req);
                try {
                    DatagramPacket reply = new DatagramPacket(new byte[256], 256);
                    socket.receive(reply);
                    System.out.println("Server time: " + new String(reply.getData(), 0, reply.getLength()));
                    return;
                } catch (SocketTimeoutException e) {
                    System.out.println("Attempt " + attempt + " timed out, retrying...");
                }
            }
            System.out.println("Server not responding.");
        }
    }
}
