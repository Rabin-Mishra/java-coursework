import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

// Practical 5: multi-client chat server. Each client gets its own thread from a pool.
public class ChatServer {
    public static final int PORT = 5050;
    // thread-safe set: many ClientHandler threads add/remove/read at the same time
    static final Set<ClientHandler> clients = ConcurrentHashMap.newKeySet();

    public static void main(String[] args) throws IOException {
        ExecutorService pool = Executors.newFixedThreadPool(20);       // up to 20 clients at once
        try (ServerSocket server = new ServerSocket(PORT)) {
            System.out.println("Chat server started on port " + PORT);
            while (true) {
                // wait for the next client
                Socket socket = server.accept();
                // serve it on another thread
                pool.execute(new ClientHandler(socket));
            }
        } finally {
            pool.shutdown();
        }
    }

    // send a line to every connected client
    static void broadcast(String message) {
        System.out.println("[log] " + message);
        for (ClientHandler c : clients) {
            c.send(message);
        }
    }

    static String who() {
        StringBuilder sb = new StringBuilder();
        for (ClientHandler c : clients) {
            sb.append(sb.length() == 0 ? "" : ", ").append(c.getName());
        }
        return sb.toString();
    }
}
