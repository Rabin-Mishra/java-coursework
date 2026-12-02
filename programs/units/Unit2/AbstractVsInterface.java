// The same idea written both ways
abstract class AbstractAnimal {                  // can hold STATE and constructors
    protected final String name;
    AbstractAnimal(String name) { this.name = name; }
    abstract String sound();
    void speak() { System.out.println(name + " says " + sound()); }   // shared code
}

interface Pet {                                  // pure capability, no state
    int MAX_AGE = 30;                            // constant only
    void play();
    default void cuddle() { System.out.println("Cuddling the pet"); }
}

class Dog extends AbstractAnimal implements Pet { // extends ONE, implements MANY
    Dog(String n) { super(n); }
    String sound() { return "Woof"; }
    public void play() { System.out.println(name + " fetches the ball"); }
}

public class AbstractVsInterface {
    public static void main(String[] args) {
        Dog d = new Dog("Tommy");
        d.speak(); d.play(); d.cuddle();
        AbstractAnimal a = d;  Pet p = d;
        System.out.println("Pet.MAX_AGE = " + Pet.MAX_AGE + ", same object? " + (a == p));
    }
}
