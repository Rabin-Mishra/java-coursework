interface Taxable {
    double TAX = 0.10;                            // 2.9 interface constant
    double tax();
}

abstract class Employee implements Taxable {      // 2.7 abstract class
    protected final String name;
    Employee(String name) { this.name = name; }
    abstract double salary();                     // abstraction
    public double tax() { return salary() * TAX; }
    void payslip() {
        System.out.printf("%-6s %-10s salary %9.1f  tax %8.1f  net %9.1f%n",
                          name, getClass().getSimpleName(), salary(), tax(), salary() - tax());
    }
}

final class Permanent extends Employee {          // 2.6 final class
    private final double monthly;
    Permanent(String n, double m) { super(n); monthly = m; }   // 2.4 super(...)
    @Override double salary() { return monthly; }              // 2.5 overriding
}

final class PartTime extends Employee {
    private final int hours; private final double rate;
    PartTime(String n, int h, double r) { super(n); hours = h; rate = r; }
    @Override double salary() { return hours * rate; }
}

final class Contract extends Employee {
    private final double lumpSum;
    Contract(String n, double l) { super(n); lumpSum = l; }
    @Override double salary() { return lumpSum; }
    @Override public double tax() { return salary() * 0.15; }  // different tax rule
}

public class Payroll {
    public static void main(String[] args) {
        Employee[] staff = {                      // 2.8 upcasting
            new Permanent("Ram", 60000),
            new PartTime("Sita", 80, 500),
            new Contract("Hari", 45000)
        };
        double total = 0;
        for (Employee e : staff) {                // 2.5 dynamic dispatch
            e.payslip();
            total += e.salary();
        }
        System.out.printf("Total salary bill = %.1f%n", total);
    }
}
