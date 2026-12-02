class Parent {
    public void show()                 { System.out.println("Parent.show"); }
    protected void help()              { System.out.println("Parent.help"); }
    static void info()                 { System.out.println("Parent.info"); }
    private void secret()              { System.out.println("Parent.secret"); }
    final void rule()                  { System.out.println("Parent.rule"); }
    void read() throws Exception       { }
}

class Child extends Parent {
    @Override public void show()       { System.out.println("Child.show"); }   // same access
    @Override public void help()       { System.out.println("Child.help"); }   // wider access: OK
    static void info()                 { System.out.println("Child.info"); }   // HIDING
    void secret()                      { System.out.println("Child.secret"); } // NEW method
    @Override void read()              { }   // may throw fewer/narrower checked exceptions
    // void show() { }                 ERROR: weaker access than public
    // void rule() { }                 ERROR: final method cannot be overridden
}

public class RulesDemo {
    public static void main(String[] args) {
        Parent p = new Child();
        p.show(); p.help(); p.rule();
        Child.info();
        new Child().secret();
        System.out.println("Compiles: all overriding rules respected");
    }
}
