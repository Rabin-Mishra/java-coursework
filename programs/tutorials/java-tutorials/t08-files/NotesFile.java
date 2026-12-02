import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;

// Modern file I/O with java.nio.file (Java 11+)
public class NotesFile {
    public static void main(String[] args) throws IOException {
        Path file = Path.of("notes.txt");

        Files.writeString(file, "Java is fun\n");                       // create / overwrite
        Files.writeString(file, "Files are easy with NIO\n",
                          StandardOpenOption.APPEND);                    // add to the end

        List<String> lines = Files.readAllLines(file);                   // read everything
        for (int i = 0; i < lines.size(); i++) {
            System.out.println((i + 1) + ": " + lines.get(i));
        }
        System.out.println("Size: " + Files.size(file) + " bytes");
        System.out.println("Absolute path: " + file.toAbsolutePath().getFileName());
    }
}
