import java.io.*;
import java.net.*;
import java.util.Scanner;

public class EchoClient {
    public static void main(String[] args) throws IOException {
        try (Socket s = new Socket("localhost", 6000);
             var in  = new BufferedReader(
                       new InputStreamReader(s.getInputStream()));
             var out = new PrintWriter(s.getOutputStream(), true)) {
            Scanner kb = new Scanner(System.in);
            System.out.println("Type messages ('bye' to quit)");
            while (true) {
                String msg = kb.nextLine();
                out.println(msg);  // send line
                if (msg.equalsIgnoreCase("bye")) break;
                System.out.println(in.readLine());  // print reply
            }
        }
    }
}
