class Animal {
    void eat()  { System.out.println("Animal eats"); }
}
class Dog extends Animal {
    @Override void eat()  { System.out.println("Dog eats bones"); }
    void bark() { System.out.println("Dog barks"); }
}

public class CastDemo {
    public static void main(String[] args) {
        Animal a = new Dog();     // UPCASTING (automatic)
        a.eat();                  // Dog's eat() runs: dynamic dispatch
        // a.bark();              // ERROR: Animal has no bark()

        Dog d = (Dog) a;          // DOWNCASTING (explicit)
        d.bark();

        Animal x = new Animal();
        if (x instanceof Dog) {   // check before casting
            ((Dog) x).bark();
        } else {
            System.out.println("x is not a Dog - cast skipped");
        }
    }
}
