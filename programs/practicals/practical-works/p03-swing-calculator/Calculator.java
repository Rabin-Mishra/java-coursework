import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

// Practical 3: Swing Calculator (labels, a text field, 20 buttons, one event handler)
public class Calculator {
    private static final String[] KEYS = {
        "C", "<-", "%", "/",
        "7", "8", "9", "*",
        "4", "5", "6", "-",
        "1", "2", "3", "+",
        "00", "0", ".", "="};

    private final CalculatorEngine engine = new CalculatorEngine();
    private final JFrame frame = new JFrame("Cosmos Calculator");
    private final JLabel historyLabel = new JLabel(" ", SwingConstants.RIGHT);
    private final JTextField display = new JTextField("0");

    private void createAndShow() {
        historyLabel.setForeground(Color.GRAY);
        display.setEditable(false);                       // only buttons change it
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setFont(new Font("SansSerif", Font.BOLD, 28));

        JPanel top = new JPanel(new BorderLayout(4, 4));
        top.add(historyLabel, BorderLayout.NORTH);
        top.add(display, BorderLayout.CENTER);

        JPanel keys = new JPanel(new GridLayout(5, 4, 6, 6)); // 5 rows x 4 columns
        for (String k : KEYS) {
            JButton b = new JButton(k);
            b.setFont(new Font("SansSerif", Font.BOLD, 18));
            if (k.equals("=")) {
                b.setBackground(new Color(0xC0392B));
                b.setForeground(Color.WHITE);
            }
            b.addActionListener(this::onKey);              // same handler for every button
            keys.add(b);
        }

        JPanel root = new JPanel(new BorderLayout(8, 8));
        root.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        root.add(top, BorderLayout.NORTH);
        root.add(keys, BorderLayout.CENTER);

        frame.setContentPane(root);
        frame.setSize(300, 380);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    // ONE event handler: the button text says what to do
    private void onKey(ActionEvent e) {
        String k = e.getActionCommand();
        switch (k) {
            case "C" -> engine.clear();
            case "<-" -> engine.backspace();
            case "%" -> engine.percent();
            case "=" -> engine.equalsPressed();
            case "+", "-", "*", "/" -> engine.operator(k);
            default -> {                                   // digits, 00 and .
                for (char c : k.toCharArray()) engine.digit(String.valueOf(c));
            }
        }
        display.setText(engine.getDisplay());
        historyLabel.setText(engine.getHistory().isEmpty() ? " " : engine.getHistory());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Calculator().createAndShow());
    }
}
