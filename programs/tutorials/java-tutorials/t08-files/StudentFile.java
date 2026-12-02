import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

// Character streams + try-with-resources: write and read a CSV file
public class StudentFile {
    public static void main(String[] args) {
        String file = "students.csv";

        // WRITE: try-with-resources closes the writer automatically
        try (BufferedWriter out = new BufferedWriter(new FileWriter(file))) {
            out.write("roll,name,marks");
            out.newLine();
            out.write("1,Aarav,82");
            out.newLine();
            out.write("2,Bina,67");
            out.newLine();
            out.write("3,Chiran,91");
            out.newLine();
            System.out.println("Saved " + file);
        } catch (IOException e) {
            System.out.println("Write failed: " + e.getMessage());
        }

        // READ: line by line
        try (BufferedReader in = new BufferedReader(new FileReader(file))) {
            in.readLine();                                // skip the header line
            String line;
            double total = 0;
            int count = 0;
            while ((line = in.readLine()) != null) {      // null = end of file
                String[] parts = line.split(",");
                System.out.println(parts[1] + " scored " + parts[2]);
                total += Double.parseDouble(parts[2]);
                count++;
            }
            System.out.printf("Average: %.2f%n", total / count);
        } catch (IOException e) {
            System.out.println("Read failed: " + e.getMessage());
        }
    }
}
