// File: HelloCosmos.java  (file name must match the public class)
public class HelloCosmos {

    public static void main(String[] args) {
        String college = "Cosmos College";   // a String variable
        int year = 2026;                      // an int variable
        System.out.println("Hello from " + college);
        System.out.println("Batch: " + year);

        if (args.length > 0) {                // command-line argument given?
            System.out.println("Hi, " + args[0]);
        }
    }
}
