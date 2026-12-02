class Parent {
    public void show()   { }
    static void info()   { }
    private void secret(){ }
    final void rule()    { }
}

class Child extends Parent {
    // void show() { }    ERROR: weaker access than public
    static void info() { }   // HIDING, not overriding
    void secret() { }        // NEW method, not overriding
    // void rule() { }    ERROR: final cannot be overridden
}

public class RulesDemo {
    public static void main(String[] args) {
        System.out.println("Compiles: rules respected");
    }
}
