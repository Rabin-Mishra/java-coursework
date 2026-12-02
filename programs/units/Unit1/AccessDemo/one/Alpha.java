package one;

public class Alpha {
    public    int a = 1;      // everyone
    protected int b = 2;      // package one + subclasses anywhere
              int c = 3;      // default: package one only
    private   int d = 4;      // Alpha only

    public void showAll() {   // inside Alpha: everything is visible
        System.out.println("Alpha    sees a b c d = " + a + " " + b + " " + c + " " + d);
    }
}
