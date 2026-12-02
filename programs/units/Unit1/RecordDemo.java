// Java 16+: a record is an immutable data class in one line
record Course(String code, int credits) {
    Course {                                   // compact constructor: validation
        if (credits <= 0)
            throw new IllegalArgumentException("credits must be positive");
    }
}

public class RecordDemo {
    public static void main(String[] args) {
        Course c1 = new Course("CMP 212", 3);
        Course c2 = new Course("CMP 212", 3);
        System.out.println(c1);                         // auto toString()
        System.out.println(c1.code() + " has " + c1.credits() + " credits");  // accessors
        System.out.println("equal? " + c1.equals(c2));  // value equality
        try {
            new Course("BAD 101", 0);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
    }
}
