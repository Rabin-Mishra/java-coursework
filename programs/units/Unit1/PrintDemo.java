public class PrintDemo {
    public static void main(String[] args) {
        System.out.print("Java ");             // no new line after printing
        System.out.print("is ");
        System.out.println("fun!");            // new line after printing
        System.out.println(3 + 4);             // 7  (numbers are added)
        System.out.println("3" + 4);           // 34 (String + number = join)
        System.out.println("Sum = " + 3 + 4);  // Sum = 34 (left to right)
        System.out.println("Sum = " + (3 + 4));// Sum = 7  (brackets first)
        System.out.printf("CGPA: %.2f, Roll: %d, Name: %s%n", 3.8765, 101, "Aarav");
    }
}
