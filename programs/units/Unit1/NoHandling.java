public class NoHandling {
    public static void main(String[] args) {
        System.out.println("Start");
        int a = 10, b = 0;
        int c = a / b;                       // ArithmeticException here
        System.out.println("Result = " + c); // never runs
        System.out.println("End");           // never runs
    }
}
