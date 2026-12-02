// The calculator's brain: no Swing code here, so it is easy to test and reuse
public class CalculatorEngine {
    private String display = "0";
    private String history = "";
    private double stored = 0;
    private String pendingOp = null;        // + - * /  or null
    private boolean startNew = true;        // next digit starts a new number

    public void digit(String d) {
        if (startNew || display.equals("0") || display.startsWith("Cannot")) {
            display = d.equals(".") ? "0." : d;
            startNew = false;
        } else if (!(d.equals(".") && display.contains("."))) {   // only one decimal point
            display += d;
        }
    }

    public void operator(String op) {
        if (pendingOp != null && !startNew) {
            equalsPressed();                // 2 + 3 * ... -> first work out 2 + 3
        }
        stored = value();
        pendingOp = op;
        history = format(stored) + " " + op;
        startNew = true;
    }

    public void equalsPressed() {
        if (pendingOp == null) return;
        double b = value();
        history = format(stored) + " " + pendingOp + " " + format(b) + " =";
        switch (pendingOp) {
            case "+" -> display = format(stored + b);
            case "-" -> display = format(stored - b);
            case "*" -> display = format(stored * b);
            case "/" -> display = (b == 0) ? "Cannot divide by 0" : format(stored / b);
            default -> throw new IllegalStateException("Unknown operator " + pendingOp);
        }
        pendingOp = null;
        startNew = true;
    }

    public void percent()   { display = format(value() / 100); startNew = true; }

    public void backspace() {
        if (startNew) return;
        display = display.length() > 1 ? display.substring(0, display.length() - 1) : "0";
    }

    public void clear() {
        display = "0";
        history = "";
        stored = 0;
        pendingOp = null;
        startNew = true;
    }

    private double value() {
        try {
            return Double.parseDouble(display);
        } catch (NumberFormatException e) {   // e.g. the "Cannot divide" message
            return 0;
        }
    }

    // 12.0 -> "12",  0.1 + 0.2 -> "0.3"
    private static String format(double v) {
        if (v == Math.rint(v) && Math.abs(v) < 1e15) return String.valueOf((long) v);
        return String.valueOf(Math.round(v * 1e10) / 1e10);
    }

    public String getDisplay() { return display; }
    public String getHistory() { return history; }
}
