class Animal { String name() { return getClass().getSimpleName(); } }
class Dog extends Animal { void bark() { System.out.println("  Dog barks: Woof!"); } }
class Cat extends Animal { void meow() { System.out.println("  Cat says: Meow!"); } }
class Cow extends Animal { }

public class PatternCast {
    public static void main(String[] args) {
        Animal[] zoo = { new Dog(), new Cat(), new Cow(), new Dog() };   // upcasting into array
        for (Animal a : zoo) {
            System.out.println(a.name() + ":");
            if (a instanceof Dog d) {          // Java 16+: test + cast in one step
                d.bark();
            } else if (a instanceof Cat c) {
                c.meow();
            } else {
                System.out.println("  no special sound");
            }
        }
        Object o = zoo[1];                     // upcast all the way to Object
        String kind = switch (o) {             // Java 21 pattern switch
            case Dog dg -> "a dog";
            case Cat ct -> "a cat";
            default     -> "something else";
        };
        System.out.println("zoo[1] is " + kind);
    }
}
