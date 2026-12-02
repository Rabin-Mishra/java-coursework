public class InheritanceDemo {
    public static void main(String[] args) {
        Teacher t = new Teacher("Ram Sir", 60_000, "Java");   // watch the constructor order
        System.out.println("-----");
        t.print();
        System.out.println(t.role());
        System.out.println(t.payslip());

        Person p = t;                                // upcasting: a Teacher IS-A Person
        System.out.println("Via Person ref: " + p.role());   // still Teacher's role()

        if (p instanceof Teacher teacher) {          // pattern matching (Java 16+)
            System.out.println("Downcast OK, net pay = " + teacher.netPay());
        }

        Printable[] printables = { t, () -> System.out.println("A lambda can be Printable too") };
        for (Printable pr : printables) {
            pr.print();                              // interface reference
        }
    }
}
