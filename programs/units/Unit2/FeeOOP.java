// Object-oriented style: each object owns its data and behaviour
class Student {
    private final String name;
    private int credits;

    Student(String name, int credits) {
        this.name = name;
        setCredits(credits);
    }
    void setCredits(int c) {
        if (c <= 0) throw new IllegalArgumentException("credits must be positive");
        credits = c;
    }
    double calculateFee()  { return credits * 2500.0; }
    void printReceipt()    { System.out.println(name + " pays Rs. " + calculateFee()); }
}

public class FeeOOP {
    public static void main(String[] args) {
        Student[] list = { new Student("Aarav", 18), new Student("Sita", 21) };
        for (Student s : list) s.printReceipt();       // the object knows what to do
        try {
            list[0].setCredits(-5);                     // invalid change is refused
        } catch (IllegalArgumentException e) {
            System.out.println("Refused: " + e.getMessage());
        }
        list[0].printReceipt();
    }
}
