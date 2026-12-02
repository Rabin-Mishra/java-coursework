import java.io.FileReader;
import java.io.FileNotFoundException;
import java.io.IOException;

public class ThrowsDemo {
    // checked exception: must be declared with throws (or caught)
    static void openFile(String name) throws FileNotFoundException {
        FileReader fr = new FileReader(name);     // may throw FileNotFoundException
        System.out.println(name + " opened");
    }
    public static void main(String[] args) {
        try {
            openFile("marks.txt");                // file does not exist
        } catch (FileNotFoundException e) {
            System.out.println("Handled: " + e.getMessage());
        }
    }
}
