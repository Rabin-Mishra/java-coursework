// w3schools style
class Vehicle {
    protected String brand = "Ford";          // Vehicle attribute
    public void honk() {                      // Vehicle method
        System.out.println("Tuut, tuut!");
    }
}

class Car extends Vehicle {
    private String modelName = "Mustang";     // Car attribute

    public static void main(String[] args) {
        Car myCar = new Car();
        myCar.honk();                         // inherited method
        System.out.println(myCar.brand + " " + myCar.modelName);
    }
}

public class SingleInheritance {
    public static void main(String[] args) { Car.main(args); }
}
