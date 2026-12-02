abstract class Animal {
    abstract void sound();
    abstract void move();
}
abstract class Bird extends Animal {          // overrides only ONE -> must stay abstract
    @Override void move() { System.out.println("Bird flies"); }
}
class Crow extends Bird {                     // concrete: overrides the remaining one
    @Override void sound() { System.out.println("Crow caws"); }
}

public class PartialAbstract {
    public static void main(String[] args) {
        Animal a = new Crow();
        a.sound();
        a.move();
    }
}
