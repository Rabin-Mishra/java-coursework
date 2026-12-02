class Counter {
    static int count = 0;              // ONE copy shared by all objects
    int id;                            // one copy per object

    static {                           // static block: runs once when class loads
        System.out.println("Counter class loaded");
    }
    Counter() {
        count++;
        id = count;
    }
    static void showCount() {          // static method: no object needed
        System.out.println("Objects created = " + count);
        // System.out.println(id);     // ERROR: non-static field from static context
    }
}

public class StaticDemo {
    public static void main(String[] args) {
        System.out.println("main started");
        Counter a = new Counter();
        Counter b = new Counter();
        Counter c = new Counter();
        System.out.println("ids: " + a.id + " " + b.id + " " + c.id);
        Counter.showCount();           // called with the CLASS name
        System.out.println("Math.sqrt(144) = " + Math.sqrt(144));  // a JDK static method
    }
}
