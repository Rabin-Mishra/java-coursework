public class Employee extends Person {   // single inheritance
    protected final double salary;

    public Employee(String name, double salary) {
        super(name);                     // must be the FIRST statement
        this.salary = salary;
        System.out.println("2. Employee constructor");
    }

    @Override
    public String role() {
        return "Employee";
    }
}
