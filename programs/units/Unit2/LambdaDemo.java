@FunctionalInterface
interface Greeter {
    void greet(String name);          // the ONE abstract method

    default void welcome() {          // Java 8: default method (has a body)
        System.out.println("Welcome to " + college());
    }
    static void about() {             // Java 8: static method
        System.out.println("Greeter v1.0");
    }
    private String college() {        // Java 9: private helper
        return "Cosmos College";
    }
}

public class LambdaDemo {
    public static void main(String[] args) {
        Greeter g = name -> System.out.println("Namaste, " + name);   // lambda
        g.greet("Bishal");
        g.welcome();
        Greeter.about();

        Greeter loud = new Greeter() {                                // anonymous class (old way)
            public void greet(String n) { System.out.println("HELLO, " + n.toUpperCase()); }
        };
        loud.greet("Bishal");
    }
}
