// Benefits of inheritance: write once in the parent, reuse in every child
class Employee {
    protected String name;
    protected double basic;

    Employee(String name, double basic) { this.name = name; this.basic = basic; }

    double salary() { return basic; }               // common behaviour
    void payslip() {                                // written ONCE, reused by all
        System.out.printf("%-8s %-10s Rs. %,10.2f%n", name, getClass().getSimpleName(), salary());
    }
}

class Manager extends Employee {
    private final double allowance;
    Manager(String n, double b, double a) { super(n, b); allowance = a; }
    @Override double salary() { return basic + allowance; }        // specialised
}

class Developer extends Employee {
    private final int overtimeHours;
    Developer(String n, double b, int h) { super(n, b); overtimeHours = h; }
    @Override double salary() { return basic + overtimeHours * 500; }
}

class Intern extends Employee {                     // adds nothing: pure reuse
    Intern(String n, double b) { super(n, b); }
}

public class ReuseDemo {
    public static void main(String[] args) {
        Employee[] staff = {                        // parent references -> polymorphism
            new Manager("Ram", 80000, 20000),
            new Developer("Sita", 60000, 10),
            new Intern("Hari", 15000)
        };
        double total = 0;
        for (Employee e : staff) {
            e.payslip();                            // each object uses its own salary()
            total += e.salary();
        }
        System.out.printf("Total payroll = Rs. %,.2f%n", total);
    }
}
