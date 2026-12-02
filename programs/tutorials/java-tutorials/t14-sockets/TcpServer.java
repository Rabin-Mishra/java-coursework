import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

// TCP echo server: replies with the UPPERCASE version of each line
public class TcpServer {
    public static void main(String[] args) throws IOException {
        try (ServerSocket server = new ServerSocket(5000)) {
            System.out.println("TCP server waiting on port 5000 ...");
            while (true) {                                            // serve clients one by one
                try (Socket client = server.accept();                 // waits for a client
                     BufferedReader in = new BufferedReader(
                             new InputStreamReader(client.getInputStream()));
                     PrintWriter out = new PrintWriter(client.getOutputStream(), true)) {
                    System.out.println("Client connected: "
                            + client.getInetAddress().getHostAddress());
                    String line;
                    while ((line = in.readLine()) != null) {          // null = client closed
                        System.out.println("Received: " + line);
                        out.println(line.toUpperCase());              // reply
                    }
                    System.out.println("Client disconnected");
                }
            }
        }
    }
}
