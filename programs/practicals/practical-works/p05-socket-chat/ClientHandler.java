import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

// Talks to ONE client: first line = name, then messages. /who and /quit are commands.
public class ClientHandler implements Runnable {
    private final Socket socket;
    private PrintWriter out;
    private String name = "?";

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try (socket;
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter writer = new PrintWriter(socket.getOutputStream(), true)) {
            out = writer;
            out.println("Welcome! Type your name:");
            String first = in.readLine();
            if (first == null || first.isBlank()) return;
            name = first.trim();
            ChatServer.clients.add(this);
            ChatServer.broadcast("*** " + name + " joined the chat");

            String line;
            while ((line = in.readLine()) != null) {
                if (line.equalsIgnoreCase("/quit")) break;
                if (line.equalsIgnoreCase("/who")) {
                    send("Online: " + ChatServer.who());
                } else if (!line.isBlank()) {
                    ChatServer.broadcast(name + ": " + line);
                }
            }
        } catch (IOException e) {
            System.out.println("[log] connection problem with " + name + ": " + e.getMessage());
        } finally {
            if (ChatServer.clients.remove(this)) {
                ChatServer.broadcast("*** " + name + " left the chat");
            }
        }
    }

    // synchronized: two threads may broadcast to this client at the same moment
    synchronized void send(String message) {
        if (out != null) out.println(message);
    }

    String getName() {
        return name;
    }
}
