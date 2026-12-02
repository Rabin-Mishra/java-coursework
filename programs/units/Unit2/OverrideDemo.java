class Animal {
    void sound() { System.out.println("Some generic sound"); }
}
class Cat extends Animal {
    @Override
    void sound() { System.out.println("Cat says: Meow"); }
}
class Cow extends Animal {
    @Override
    void sound() { System.out.println("Cow says: Moo"); }
}

public class OverrideDemo {
    public static void main(String[] args) {
        Animal a;                  // parent reference
        a = new Cat();  a.sound(); // Cat's version
        a = new Cow();  a.sound(); // Cow's version

        Animal[] zoo = { new Cat(), new Cow(), new Animal() };
        for (Animal z : zoo) z.sound();   // dynamic dispatch
    }
}
