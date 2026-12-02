import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

// ONE listener for four buttons, told apart with getActionCommand()
public class MiniCalc extends JFrame implements ActionListener {
    private final JTextField a = new JTextField(6), b = new JTextField(6);
    private final JLabel result = new JLabel("Result: ");

    MiniCalc() {
        super("Mini Calculator");
        setLayout(new FlowLayout());
        add(a); add(b);
        for (String op : new String[]{"+", "−", "×", "÷"}) {
            JButton btn = new JButton(op);
            btn.addActionListener(this);           // same listener for all
            add(btn);
        }
        add(result);
        setSize(330, 120);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        try {
            double x = Double.parseDouble(a.getText()), y = Double.parseDouble(b.getText());
            double r = switch (e.getActionCommand()) {     // which button?
                case "+" -> x + y;
                case "−" -> x - y;
                case "×" -> x * y;
                default  -> {
                    if (y == 0) throw new ArithmeticException("cannot divide by zero");
                    yield x / y;
                }
            };
            result.setText("Result: " + r);
        } catch (NumberFormatException ex) {
            result.setText("Enter numbers!");
        } catch (ArithmeticException ex) {
            result.setText("Error: " + ex.getMessage());
        }
    }
    public static void main(String[] args) { new MiniCalc(); }
}
