class A {
    A() { System.out.println("1. A constructor"); }
}
class B extends A {
    B() { System.out.println("2. B constructor"); }   // compiler inserts super();
}
class C extends B {
    C() { System.out.println("3. C constructor"); }
}

public class ChainDemo {
    public static void main(String[] args) {
        new C();
    }
}
