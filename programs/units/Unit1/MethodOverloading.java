public class MethodOverloading {
    // same name, different parameter lists
    static int plusMethod(int x, int y) {
        return x + y;
    }
    static double plusMethod(double x, double y) {
        return x + y;
    }
    static int plusMethod(int x, int y, int z) {
        return x + y + z;
    }
    static String plusMethod(String a, String b) {
        return a + b;
    }

    public static void main(String[] args) {
        System.out.println("int:    " + plusMethod(8, 5));
        System.out.println("double: " + plusMethod(4.3, 6.26));
        System.out.println("3 int:  " + plusMethod(1, 2, 3));
        System.out.println("String: " + plusMethod("Cosmos ", "College"));
    }
}
