import java.io.*;
import java.net.*;

public class SquareServer {
    public static void main(String[] args) throws IOException {
        try (ServerSocket server = new ServerSocket(5000)) {
            System.out.println("Waiting on port 5000...");
            Socket s = server.accept();  // 1. wait (blocks)
            System.out.println("Client: " + s.getInetAddress());

            var in  = new DataInputStream(s.getInputStream());
            var out = new DataOutputStream(s.getOutputStream());

            int n = in.readInt();                 // 2. receive
            System.out.println("Received " + n);
            out.writeInt(n * n);                  // 3. reply
            s.close();                            // 4. close
        }
    }
}
