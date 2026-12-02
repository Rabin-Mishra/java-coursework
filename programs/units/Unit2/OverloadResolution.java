public class OverloadResolution {
    static void show(int x)     { System.out.println("int version: " + x); }
    static void show(long x)    { System.out.println("long version: " + x); }
    static void show(double x)  { System.out.println("double version: " + x); }
    static void show(Integer x) { System.out.println("Integer (boxing) version: " + x); }
    static void show(int... x)  { System.out.println("varargs version, count = " + x.length); }

    public static void main(String[] args) {
        byte b = 10;
        show(b);          // exact? no byte version -> widening to int
        show(10L);        // exact long
        show(3.5f);       // float widened to double
        show(Integer.valueOf(7));   // exact Integer
        show();           // only varargs fits
        show(1, 2, 3);    // varargs
    }
}
