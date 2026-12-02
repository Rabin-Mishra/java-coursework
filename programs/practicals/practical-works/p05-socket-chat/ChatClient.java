import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

// Chat client: one thread LISTENS to the server, the main thread SENDS what you type.
// Usage: java ChatClient            (server on this PC)
//        java ChatClient 192.168.1.10   (server on another PC in the lab)
public class ChatClient {
    static final int PORT = 5050;                                  // must match the server

    public static void main(String[] args) throws IOException {
        String host = args.length > 0 ? args[0] : "localhost";
        try (Socket socket = new Socket(host, PORT);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
             Scanner keyboard = new Scanner(System.in)) {

            Thread listener = new Thread(() -> {                    // background receiver
                try {
                    String line;
                    while ((line = in.readLine()) != null) {
                        System.out.println(line);
                    }
                } catch (IOException e) {
                    // socket closed: we are leaving
                }
            });
            listener.setDaemon(true);                               // does not keep the JVM alive
            listener.start();

            while (keyboard.hasNextLine()) {
                String msg = keyboard.nextLine();
                out.println(msg);
                if (msg.equalsIgnoreCase("/quit")) break;
            }
        }
        System.out.println("Disconnected.");
    }
}
