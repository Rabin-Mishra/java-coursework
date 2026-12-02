class Animal {
    void eat()  { System.out.println("Eating..."); }
}
class Dog extends Animal {          // single
    void bark() { System.out.println("Barking..."); }
}
class Puppy extends Dog {           // multilevel
    void weep() { System.out.println("Weeping..."); }
}

public class MultiLevelDemo {
    public static void main(String[] args) {
        Puppy p = new Puppy();
        p.eat();     // from Animal (grandparent)
        p.bark();    // from Dog (parent)
        p.weep();    // its own
        System.out.println(p instanceof Dog);
        System.out.println(p instanceof Animal);
    }
}
