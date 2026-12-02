import java.io.*;
import java.net.*;

public class EchoServer {
    public static void main(String[] args) throws IOException {
        ServerSocket server = new ServerSocket(6000);
        System.out.println("Echo server on port 6000");
        while (true) {  // serve many clients
            Socket client = server.accept();
            System.out.println("Client joined from port " + client.getPort());
            new Thread(() -> handle(client)).start(); // 1 thread each
        }
    }
    static void handle(Socket s) {
        try (s;
             var in  = new BufferedReader(
                       new InputStreamReader(s.getInputStream()));
             var out = new PrintWriter(s.getOutputStream(), true)) {
            String line;
            while ((line = in.readLine()) != null) {
                if (line.equalsIgnoreCase("bye")) break;
                out.println("ECHO: " + line.toUpperCase());
            }
            System.out.println("Client left: " + s.getPort());
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
