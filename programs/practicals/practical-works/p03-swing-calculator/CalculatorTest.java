// Console test of the engine - no window needed:  java CalculatorTest
public class CalculatorTest {
    static int failures = 0;

    static void check(String keys, String expected) {
        CalculatorEngine c = new CalculatorEngine();
        for (String k : keys.split(" ")) {
            switch (k) {
                case "+", "-", "*", "/" -> c.operator(k);
                case "=" -> c.equalsPressed();
                case "%" -> c.percent();
                case "<-" -> c.backspace();
                case "C" -> c.clear();
                default -> { for (char ch : k.toCharArray()) c.digit(String.valueOf(ch)); }
            }
        }
        boolean ok = c.getDisplay().equals(expected);
        if (!ok) failures++;
        System.out.printf("%-22s -> %-20s %s%n", keys, c.getDisplay(),
                ok ? "OK" : "FAIL, expected " + expected);
    }

    public static void main(String[] args) {
        check("12 + 8 =", "20");
        check("7 / 2 =", "3.5");
        check("2 + 3 * 4 =", "20");           // works left to right like a basic calculator
        check("0.1 + 0.2 =", "0.3");
        check("9 / 0 =", "Cannot divide by 0");
        check("150 <- * 2 =", "30");
        check("200 % ", "2");
        check("5 * 5 = C", "0");
        System.out.println(failures == 0 ? "All tests passed" : failures + " test(s) failed");
    }
}
