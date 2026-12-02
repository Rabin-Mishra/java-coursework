public class Variables {
    static int count = 0;                 // static (class) variable
    int roll = 101;                       // instance variable

    public static void main(String[] args) {
        int marks = 85;                   // local variable
        final double PI = 3.14159;        // constant: cannot be changed
        var city = "Pokhara";             // Java 10+: type inferred as String

        int x = 5, y = 6, z = 50;         // many variables in one line
        System.out.println(x + y + z);

        Variables obj = new Variables();
        System.out.println("marks=" + marks + " roll=" + obj.roll + " count=" + count);
        System.out.println("PI=" + PI + " city=" + city);
        // PI = 3.14;   // ERROR: cannot assign a value to final variable PI
    }
}
