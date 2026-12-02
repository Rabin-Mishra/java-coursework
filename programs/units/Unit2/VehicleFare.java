abstract class Vehicle {
    private final String number;
    Vehicle(String number) { this.number = number; }
    abstract double fare(double km);              // every vehicle MUST define it
    void ticket(double km) {
        System.out.printf("%-5s %-8s %5.1f km  Rs. %7.2f%n",
                          getClass().getSimpleName(), number, km, fare(km));
    }
}
class Bus extends Vehicle {
    Bus(String n) { super(n); }
    double fare(double km) { return 20 + km * 2; }
}
class Taxi extends Vehicle {
    Taxi(String n) { super(n); }
    double fare(double km) { return 100 + km * 45; }
}
class Bike extends Vehicle {
    Bike(String n) { super(n); }
    double fare(double km) { return km * 18; }
}

public class VehicleFare {
    public static void main(String[] args) {
        Vehicle[] fleet = { new Bus("Ga 1 Kha"), new Taxi("Ba 2 Ja"), new Bike("Ga 3 Pa") };
        for (Vehicle v : fleet) v.ticket(15);
    }
}
