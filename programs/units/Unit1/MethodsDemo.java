public class MethodsDemo {
    // static method: called without an object
    static int square(int n) {
        return n * n;
    }
    // instance method: needs an object
    void greet(String name) {
        System.out.println("Namaste, " + name + "!");
    }
    // method that tries to change its parameter
    static void change(int value, int[] arr) {
        value = 100;          // changes only the local copy
        arr[0] = 100;         // changes the object the reference points to
    }

    public static void main(String[] args) {
        System.out.println("square(7) = " + square(7));
        new MethodsDemo().greet("Rabin");

        int v = 1; int[] a = {1, 2};
        change(v, a);
        System.out.println("v = " + v + ", a[0] = " + a[0]);   // Java is pass-by-value
    }
}
