// Multilevel inheritance (Person -> Employee -> Teacher)
// + multiple interfaces (Payable, Printable)
public class Teacher extends Employee implements Payable, Printable {
    private final String subject;

    public Teacher(String name, double salary, String subject) {
        super(name, salary);
        this.subject = subject;
        System.out.println("3. Teacher constructor");
    }

    @Override
    public String role() {
        return "Teacher, a kind of " + super.role();   // reuse the parent version
    }

    @Override
    public double netPay() {
        return salary * (1 - TAX_RATE);
    }

    @Override
    public void print() {
        System.out.println(getName() + " teaches " + subject);
    }
}
