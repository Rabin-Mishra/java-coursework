package one;

public class Beta {                        // same package, NOT a subclass
    public void show() {
        Alpha x = new Alpha();
        System.out.println("Beta     sees a b c   = " + x.a + " " + x.b + " " + x.c);
        // x.d  -> ERROR: d has private access in Alpha
    }
}
