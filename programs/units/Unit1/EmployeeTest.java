class Employee {
    private int id;
    private String name;
    private double salary;

    Employee(int id, String name, double salary) {     // parameterised constructor
        this.id = id; this.name = name; this.salary = salary;
    }
    double getSalary() { return salary; }
    void display() { System.out.printf("%d  %s  Rs. %.2f%n", id, name, salary); }
}

public class EmployeeTest {
    public static void main(String[] args) {
        Employee e1 = new Employee(101, "Hari", 55000);
        Employee e2 = new Employee(102, "Gita", 62000);
        Employee high = (e1.getSalary() > e2.getSalary()) ? e1 : e2;
        System.out.print("Employee with higher salary: ");
        high.display();
    }
}
