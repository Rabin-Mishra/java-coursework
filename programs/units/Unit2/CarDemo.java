class Car {
    String brand;
    int speed;

    void accelerate(int amount) {
        speed += amount;
        System.out.println(brand + " at " + speed + " km/h");
    }
}

public class CarDemo {
    public static void main(String[] args) {
        Car c1 = new Car();      // object 1
        c1.brand = "Tata";
        c1.accelerate(40);

        Car c2 = new Car();      // object 2
        c2.brand = "Hyundai";
        c2.accelerate(60);

        c1.accelerate(20);       // only c1 changes
        System.out.println("c2 is still at " + c2.speed + " km/h");
    }
}
