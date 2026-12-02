import java.io.*;
import java.nio.file.*;

public class FileIO {
    public static void main(String[] args) {
        // try-with-resources: br and out are closed automatically (in reverse order)
        try (BufferedReader br = new BufferedReader(new FileReader("marks.txt"));
             BufferedWriter out = new BufferedWriter(new FileWriter("report.txt"))) {
            String line;
            int total = 0, count = 0;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(" ");
                int m = Integer.parseInt(parts[1]);
                total += m; count++;
                out.write(parts[0].toUpperCase() + " -> " + (m >= 80 ? "Distinction" : "First"));
                out.newLine();
            }
            out.write("Average = " + (double) total / count);
            System.out.println("report.txt written");
        } catch (IOException e) {
            System.err.println("File error: " + e.getMessage());
        }

        // Modern one-liner read (java.nio.file, Java 11)
        try {
            System.out.print(Files.readString(Path.of("report.txt")));
            System.out.println();
        } catch (IOException e) {
            System.out.println(e);
        }

        // Missing file -> checked FileNotFoundException handled
        try (FileReader fr = new FileReader("missing.txt")) {
            System.out.println("opened");
        } catch (FileNotFoundException e) {
            System.out.println("Not found: " + e.getMessage());
        } catch (IOException e) {
            System.out.println(e);
        }
    }
}
