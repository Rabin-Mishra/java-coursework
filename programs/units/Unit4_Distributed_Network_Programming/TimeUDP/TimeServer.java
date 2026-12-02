import java.net.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// Lab 4: UDP time server - replies to "TIME" with the current date and time
public class TimeServer {
    public static void main(String[] args) throws Exception {
        try (DatagramSocket socket = new DatagramSocket(9876)) {
            System.out.println("Time server on UDP 9876");
            byte[] buf = new byte[256];
            while (true) {
                DatagramPacket req = new DatagramPacket(buf, buf.length);
                socket.receive(req);
                String cmd = new String(req.getData(), 0, req.getLength()).trim();
                String answer = cmd.equalsIgnoreCase("TIME")
                    ? LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))
                    : "ERROR: send TIME";
                byte[] out = answer.getBytes();
                socket.send(new DatagramPacket(out, out.length, req.getAddress(), req.getPort()));
                System.out.println(cmd + " request from " + req.getAddress().getHostAddress() + ":" + req.getPort());
            }
        }
    }
}
