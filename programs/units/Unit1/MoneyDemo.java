import java.math.BigDecimal;
import java.math.RoundingMode;

public class MoneyDemo {
    public static void main(String[] args) {
        System.out.println(0.1 + 0.2);                 // binary floating point error
        System.out.println(0.1 + 0.2 == 0.3);

        BigDecimal a = new BigDecimal("0.10");          // always use the String constructor
        BigDecimal b = new BigDecimal("0.20");
        System.out.println(a.add(b));                   // exact
        System.out.println(a.add(b).compareTo(new BigDecimal("0.30")) == 0);

        BigDecimal fee = new BigDecimal("125000.00");
        BigDecimal perSem = fee.divide(new BigDecimal("8"), 2, RoundingMode.HALF_UP);
        System.out.println("Fee per semester = Rs. " + perSem);

        var total = 0;                                  // var: type inferred (int), Java 10+
        for (var m : new int[]{70, 80, 90}) total += m;
        System.out.println("total = " + total);
    }
}
