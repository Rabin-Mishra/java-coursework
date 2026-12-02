package edu.cosmos.app;

import edu.cosmos.util.MathUtil;          // our own package
import java.time.LocalDate;               // a JDK package

public class DataTypesDemo {
    public static void main(String[] args) {
        // 1. the 8 primitive types
        byte    b  = 100;                 // 1 byte
        short   s  = 30_000;              // 2 bytes (underscores improve readability)
        int     i  = 2_000_000;           // 4 bytes - default for whole numbers
        long    l  = 9_000_000_000L;      // 8 bytes - note the L
        float   f  = 3.14f;               // 4 bytes - note the f
        double  d  = 3.141592653589793;   // 8 bytes - default for decimals
        char    c  = 'J';                 // 2 bytes - one Unicode character
        boolean ok = true;                // true / false
        System.out.println(b + " " + s + " " + i + " " + l);
        System.out.println(f + " " + d + " " + c + " " + ok);

        // 2. limits and overflow
        int max = Integer.MAX_VALUE;
        System.out.println("int max = " + max + ", max + 1 = " + (max + 1));   // overflow!

        // 3. type casting
        int marks = 89;
        double wide = marks;              // widening: automatic
        int narrow = (int) 9.99;          // narrowing: explicit, decimals cut off
        System.out.println("widening: " + wide + ", narrowing: " + narrow);
        System.out.println("7 / 2 = " + (7 / 2) + ", 7 / 2.0 = " + (7 / 2.0));

        // 4. wrapper classes and String
        Integer boxed = marks;            // autoboxing int -> Integer
        int parsed = Integer.parseInt("42");
        String college = "Cosmos";
        System.out.println(boxed + parsed + " " + college.toUpperCase() + " " + college.length());

        // 5. var: the compiler infers the type (Java 10+)
        var exam = LocalDate.of(2026, 12, 15);
        System.out.println("Exam day: " + exam.getDayOfWeek());

        // 6. using our own package
        System.out.println("Average: " + MathUtil.average(70, 85, 90));
        System.out.println("Is 7 even? " + MathUtil.isEven(7));
    }
}
