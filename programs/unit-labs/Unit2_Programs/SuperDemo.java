class Vehicle {
    int maxSpeed = 120;
    Vehicle(String type) {
        System.out.println("Vehicle created: " + type);
    }
    void display() { System.out.println("Vehicle display"); }
}
class Bike extends Vehicle {
    int maxSpeed = 180;
    Bike() {
        super("Two-wheeler");         // 1. parent constructor
    }
    void display() {
        super.display();              // 2. parent method
                                      // 3. parent field below
        System.out.println("Bike speed  : " + maxSpeed);
        System.out.println("Parent speed: " + super.maxSpeed);
    }
}
public class SuperDemo {
    public static void main(String[] args) {
        new Bike().display();
    }
}
