class Calculator {
    int add(int a, int b)          { return a + b; }
    int add(int a, int b, int c)   { return a + b + c; }   // different number
    double add(double a, double b) { return a + b; }       // different type
    String add(String a, int b)    { return a + b; }       // different types
    String add(int a, String b)    { return a + b; }       // different order
}

public class OverloadDemo {
    public static void main(String[] args) {
        Calculator calc = new Calculator();
        System.out.println(calc.add(2, 3));       // 2 ints
        System.out.println(calc.add(2, 3, 4));    // 3 ints
        System.out.println(calc.add(2.5, 3.5));   // doubles
        System.out.println(calc.add("Room ", 5)); // String, int
        System.out.println(calc.add(5, " apples"));// int, String
        System.out.println(calc.add(2, 3.5));     // int widened to double
    }
}
