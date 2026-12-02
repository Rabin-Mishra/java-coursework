import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

// TCP client: type lines, see the server's replies, type bye to quit
public class TcpClient {
    public static void main(String[] args) throws IOException {
        try (Socket socket = new Socket("localhost", 5000);           // connect
             BufferedReader in = new BufferedReader(
                     new InputStreamReader(socket.getInputStream()));
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
             Scanner keyboard = new Scanner(System.in)) {
            System.out.println("Connected. Type a message (bye to quit):");
            while (keyboard.hasNextLine()) {
                String msg = keyboard.nextLine();
                if (msg.equalsIgnoreCase("bye")) {
                    break;
                }
                out.println(msg);                                     // send
                System.out.println("Server: " + in.readLine());       // receive
            }
        }
        System.out.println("Disconnected");
    }
}
