// Multiple inheritance of BEHAVIOUR through interfaces, and the diamond problem
interface Camera {
    default String start() {
        return "Camera ready";
    }
}

interface Phone {
    default String start() {
        return "Phone ready";
    }
}

// Both interfaces provide start(): the class MUST resolve the conflict
class SmartPhone implements Camera, Phone {
    @Override
    public String start() {
        return Camera.super.start() + " + " + Phone.super.start();   // choose / combine
    }
}

public class DiamondDemo {
    public static void main(String[] args) {
        System.out.println(new SmartPhone().start());
        // a class can extend only ONE class, but implement MANY interfaces
    }
}
