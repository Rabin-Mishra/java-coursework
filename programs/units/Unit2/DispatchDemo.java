class Parent {
    String name = "Parent field";
    static void stat()  { System.out.println("Parent static method"); }
    void inst()         { System.out.println("Parent instance method"); }
}
class Child extends Parent {
    String name = "Child field";                         // field HIDING
    static void stat()  { System.out.println("Child static method"); }   // method HIDING
    @Override void inst() { System.out.println("Child instance method"); } // OVERRIDING
}

public class DispatchDemo {
    public static void main(String[] args) {
        Parent p = new Child();          // reference type Parent, object type Child
        p.inst();                        // overridden -> decided by OBJECT  (Child)
        p.stat();                        // static     -> decided by REFERENCE (Parent)
        System.out.println(p.name);      // field      -> decided by REFERENCE (Parent)
        System.out.println(((Child) p).name);
    }
}
