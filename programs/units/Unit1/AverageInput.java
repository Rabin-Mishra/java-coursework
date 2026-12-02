import java.util.Scanner;

public class AverageInput {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        try {
            System.out.print("Total marks : ");
            int total = Integer.parseInt(in.nextLine());
            System.out.print("Subjects    : ");
            int count = Integer.parseInt(in.nextLine());
            System.out.println("Average: " + total / count);
        } catch (NumberFormatException e) {
            System.out.println("Enter digits only");
        } catch (ArithmeticException e) {
            System.out.println("Count cannot be zero");
        } finally {
            System.out.println("Done");           // runs in every case
            in.close();
        }
    }
}
