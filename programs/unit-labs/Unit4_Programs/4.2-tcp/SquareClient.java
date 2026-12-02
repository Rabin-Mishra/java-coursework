import java.io.*;
import java.net.*;
import java.util.Scanner;

public class SquareClient {
    public static void main(String[] args) throws IOException {
        // connect to the server's IP and port
        try (Socket s = new Socket("localhost", 5000)) {
            var out = new DataOutputStream(s.getOutputStream());
            var in  = new DataInputStream(s.getInputStream());

            System.out.print("Enter an integer: ");
            int n = new Scanner(System.in).nextInt();
            out.writeInt(n);                      // send
            System.out.println("Square = " + in.readInt());
        }
    }
}
