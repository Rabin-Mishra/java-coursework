import java.util.ArrayList;

public class WrapperDemo {
    public static void main(String[] args) {
        Integer n = 42;                  // autoboxing: int -> Integer
        int m = n;                       // unboxing:  Integer -> int
        Double d = Double.valueOf(9.5);  // explicit boxing
        System.out.println(n + " " + m + " " + d);

        // String <-> number conversions
        int p = Integer.parseInt("85");
        double q = Double.parseDouble("3.75");
        String s = String.valueOf(250);  // or Integer.toString(250)
        System.out.println(p + 1 + " " + (q * 2) + " " + s + "0");

        // Useful utility methods and constants
        System.out.println(Character.isDigit('7') + " " + Character.toUpperCase('j')
                           + " " + Integer.toBinaryString(10) + " " + Integer.MAX_VALUE);

        // Collections need objects -> wrappers
        ArrayList<Integer> list = new ArrayList<>();   // ArrayList<int> is illegal
        list.add(10); list.add(20);                    // autoboxing
        int sum = list.get(0) + list.get(1);           // unboxing
        System.out.println("sum = " + sum);

        // The == trap (Integer cache is -128 to 127)
        Integer a = 127, b = 127, c = 128, e = 128;
        System.out.println("127 == 127 ? " + (a == b));
        System.out.println("128 == 128 ? " + (c == e));
        System.out.println("128 equals 128 ? " + c.equals(e));
    }
}
