// File: Test.java  (in the folder that CONTAINS mypack)
import mypack.Calculator;               // or: import mypack.*;

public class Test {
    public static void main(String[] args) {
        Calculator c = new Calculator();
        System.out.println("Sum = " + c.add(5, 7));
        System.out.println("Product = " + c.multiply(5, 7));

        // fully-qualified name: no import needed
        mypack.Calculator c2 = new mypack.Calculator();
        System.out.println("Again = " + c2.add(10, 20));
    }
}
