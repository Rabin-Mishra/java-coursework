import javax.swing.*;
import java.awt.*;

// Lab exercise 3: JTextField + JComboBox + JLabel, invalid input handled
public class TempConverter {
    public static void main(String[] args) {
        JFrame f = new JFrame("Temperature Converter");
        JTextField in = new JTextField(6);
        JComboBox<String> dir = new JComboBox<>(new String[]{"°C → °F", "°F → °C"});
        JButton go = new JButton("Convert");
        JLabel out = new JLabel(" ");
        go.addActionListener(e -> {
            try {
                double v = Double.parseDouble(in.getText().trim());
                double r = dir.getSelectedIndex() == 0 ? v * 9 / 5 + 32 : (v - 32) * 5 / 9;
                out.setText(String.format("= %.1f %s", r, dir.getSelectedIndex() == 0 ? "°F" : "°C"));
            } catch (NumberFormatException ex) {
                out.setText("Not a number!");
            }
        });
        f.setLayout(new FlowLayout());
        f.add(in); f.add(dir); f.add(go); f.add(out);
        f.setSize(330, 100);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }
}
