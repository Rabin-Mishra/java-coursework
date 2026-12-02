interface Greeter {
    void greet(String name);          // the ONE abstract method

    default void welcome() {          // Java 8: default method
        System.out.println("Welcome to Cosmos College");
    }
    static void about() {             // Java 8: static method
        System.out.println("Greeter v1.0");
    }
}

public class LambdaDemo {
    public static void main(String[] args) {
        Greeter g = name -> System.out.println("Namaste, " + name);
        g.greet("Bishal");
        g.welcome();
        Greeter.about();
    }
}
