class Animal {
    Animal reproduce() { System.out.println("Animal baby"); return new Animal(); }
}
class Dog extends Animal {
    @Override
    Dog reproduce() {                 // covariant return: Dog is a subtype of Animal
        System.out.println("Puppy!");
        return new Dog();
    }
    void bark() { System.out.println("Woof"); }
}

public class CovariantDemo {
    public static void main(String[] args) {
        Dog d = new Dog();
        Dog pup = d.reproduce();      // no cast needed thanks to covariant return
        pup.bark();
    }
}
