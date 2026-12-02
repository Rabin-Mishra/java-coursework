public class Operators {
    public static void main(String[] args) {
        int a = 17, b = 5;
        // Arithmetic
        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + (a * b));
        System.out.println("a / b = " + (a / b));      // integer division
        System.out.println("a % b = " + (a % b));      // remainder
        System.out.println("17.0 / 5 = " + (17.0 / 5)); // real division
        // Increment / decrement
        int i = 10;
        System.out.println("i++ = " + i++ + ", now i = " + i);
        System.out.println("++i = " + ++i);
        // Assignment shortcuts
        int c = 10; c += 5; c *= 2;
        System.out.println("c = " + c);
        // Relational and logical
        System.out.println(a > b && b > 0);   // true
        System.out.println(a < b || b == 5);  // true
        System.out.println(!(a > b));         // false
        // Bitwise and shift
        System.out.println("5 & 3 = " + (5 & 3) + ", 5 | 3 = " + (5 | 3)
                           + ", 5 ^ 3 = " + (5 ^ 3));
        System.out.println("8 << 1 = " + (8 << 1) + ", 8 >> 2 = " + (8 >> 2));
        // Ternary
        String result = (a >= 45) ? "Pass" : "Fail";
        System.out.println("Result: " + result);
    }
}
