class Calculator {
    int add(int a, int b)          { return a + b; }
    int add(int a, int b, int c)   { return a + b + c; }
    double add(double a, double b) { return a + b; }
}

public class OverloadDemo {
    public static void main(String[] args) {
        Calculator calc = new Calculator();
        System.out.println(calc.add(2, 3));      // 2 ints
        System.out.println(calc.add(2, 3, 4));   // 3 ints
        System.out.println(calc.add(2.5, 3.5));  // doubles
    }
}
