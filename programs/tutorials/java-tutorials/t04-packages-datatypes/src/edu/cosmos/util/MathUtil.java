package edu.cosmos.util;                 // must match the folder edu/cosmos/util

// A utility class: only static methods, no objects
public final class MathUtil {
    private MathUtil() { }               // private constructor: cannot be created

    public static double average(double... nums) {    // varargs: any number of values
        if (nums.length == 0) return 0;
        double sum = 0;
        for (double n : nums) sum += n;
        return sum / nums.length;
    }

    public static boolean isEven(int n) {
        return n % 2 == 0;
    }
}
