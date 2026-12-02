class Animal { }
class Dog extends Animal { void bark() { } }

public class BadCast {
    public static void main(String[] args) {
        Animal a = new Animal();  // a plain Animal
        Dog d = (Dog) a;          // ClassCastException!
        d.bark();
    }
}
