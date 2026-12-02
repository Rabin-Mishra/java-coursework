// Hybrid = hierarchical + multiple, possible only with interfaces
interface A { default void show() { System.out.println("A.show()"); } }
interface B extends A { default void show() { System.out.println("B.show()"); } }
interface C extends A { default void show() { System.out.println("C.show()"); } }

class D implements B, C {
    @Override
    public void show() {                 // D MUST resolve the conflict itself
        B.super.show();                  // choose B's version explicitly
        C.super.show();                  // and/or C's version
        System.out.println("D.show()");
    }
}

public class HybridDemo {
    public static void main(String[] args) {
        new D().show();
    }
}
