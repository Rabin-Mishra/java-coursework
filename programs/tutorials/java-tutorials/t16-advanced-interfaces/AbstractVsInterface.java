// Abstract class = shared STATE + code;  interface = a CAPABILITY (contract)
abstract class Vehicle {
    protected final String model;               // abstract classes can hold state

    protected Vehicle(String model) {           // ... and have constructors
        this.model = model;
    }

    abstract int wheels();

    void info() {
        System.out.println(model + " has " + wheels() + " wheels");
    }
}

interface Electric {
    int batteryKwh();                           // abstract method

    default String charge() {                   // default method
        return "Charging " + batteryKwh() + " kWh battery";
    }

    static double costPerKwh() {                // static interface method
        return 12.5;
    }
}

class ElectricCar extends Vehicle implements Electric {   // extends ONE, implements MANY
    ElectricCar(String model) {
        super(model);
    }

    @Override
    int wheels() {
        return 4;
    }

    @Override
    public int batteryKwh() {
        return 40;
    }
}

public class AbstractVsInterface {
    public static void main(String[] args) {
        ElectricCar car = new ElectricCar("Tata Nexon EV");
        car.info();
        System.out.println(car.charge());
        System.out.println("Full charge costs Rs " + car.batteryKwh() * Electric.costPerKwh());
    }
}
