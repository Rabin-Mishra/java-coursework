import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

// Byte streams: copy ANY file (text, image, pdf): java CopyFile a.png b.png
public class CopyFile {
    public static void main(String[] args) {
        if (args.length != 2) {
            System.out.println("Usage: java CopyFile <source> <target>");
            return;
        }
        try (InputStream in = new FileInputStream(args[0]);
             OutputStream out = new FileOutputStream(args[1])) {
            byte[] buffer = new byte[4096];               // read 4 KB at a time
            int n;
            long total = 0;
            while ((n = in.read(buffer)) != -1) {         // -1 = end of file
                out.write(buffer, 0, n);
                total += n;
            }
            System.out.println("Copied " + total + " bytes to " + args[1]);
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("I/O error: " + e.getMessage());
        }
    }
}
