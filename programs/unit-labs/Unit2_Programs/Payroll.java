interface Taxable {
    double TAX = 0.10;
    double tax();
}

abstract class Employee implements Taxable {
    protected String name;
    Employee(String name) { this.name = name; }
    abstract double salary();                // abstraction
    public double tax() { return salary() * TAX; }
    void payslip() {
        System.out.printf("%-6s salary %8.1f tax %7.1f%n",
                          name, salary(), tax());
    }
}

final class Permanent extends Employee {
    private double monthly;
    Permanent(String n, double m) { super(n); monthly = m; }
    double salary() { return monthly; }      // overriding
}

final class PartTime extends Employee {
    private int hours; private double rate;
    PartTime(String n, int h, double r) {
        super(n); hours = h; rate = r;
    }
    double salary() { return hours * rate; } // overriding
}

public class Payroll {
    public static void main(String[] args) {
        Employee[] staff = {          // upcasting
            new Permanent("Ram", 60000),
            new PartTime("Sita", 80, 500)
        };
        for (Employee e : staff) e.payslip();   // dispatch
    }
}
