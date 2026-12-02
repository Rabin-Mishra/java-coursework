public interface Payable {
    double TAX_RATE = 0.10;              // constant: public static final

    double netPay();                     // abstract: implementing classes must write it

    default String payslip() {           // default method (Java 8+): has a body
        return String.format("%s net pay: Rs %.2f", getClass().getSimpleName(), netPay());
    }
}
