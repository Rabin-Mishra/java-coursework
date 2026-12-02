final class Constants {                       // final class: cannot be extended
    static final double PI = 3.14159;         // constant (static final, UPPER_CASE)
}
class Parent {
    final void rule() {                       // final method: cannot be overridden
        System.out.println("Parent rule cannot be overridden");
    }
}
class Child extends Parent {
    // void rule() { }       // compile error: rule() in Child cannot override rule() in Parent
}
// class X extends Constants { }   // compile error: cannot inherit from final Constants

public class FinalDemo {
    public static void main(String[] args) {
        final int x = 10;
        // x = 20;           // compile error: cannot assign a value to final variable x
        new Child().rule();
        System.out.println("PI = " + Constants.PI + ", x = " + x);

        final StringBuilder sb = new StringBuilder("Java");
        sb.append(" 21");    // allowed: the OBJECT can change
        // sb = new StringBuilder();   // not allowed: the REFERENCE is final
        System.out.println(sb);
    }
}
