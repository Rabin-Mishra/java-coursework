class Parent {
    String msg = "parent field";
    void greet() { System.out.println("Hello from Parent"); }
}
class Child extends Parent {
    String msg = "child field";
    Child() { this("default"); }                       // this(): another Child constructor
    Child(String s) { super(); System.out.println("Child(" + s + ")"); }   // super(): Parent constructor
    @Override void greet() { System.out.println("Hello from Child"); }
    void test() {
        System.out.println(this.msg + " | " + super.msg);
        this.greet();
        super.greet();
    }
}
public class ThisVsSuper {
    public static void main(String[] args) { new Child().test(); }
}
