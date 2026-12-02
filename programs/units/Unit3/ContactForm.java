import javax.swing.*;
import java.awt.*;

// Nesting: BorderLayout frame + GridLayout panel + FlowLayout panel
public class ContactForm {
    public static void main(String[] args) {
        JFrame f = new JFrame("Contact Form");

        JPanel form = new JPanel(new GridLayout(3, 2, 5, 5));    // CENTER
        form.add(new JLabel("Name"));   form.add(new JTextField());
        form.add(new JLabel("Email"));  form.add(new JTextField());
        form.add(new JLabel("Phone"));  form.add(new JTextField());
        form.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel buttons = new JPanel();                           // FlowLayout by default
        buttons.add(new JButton("Save"));
        buttons.add(new JButton("Clear"));

        f.add(form, BorderLayout.CENTER);
        f.add(buttons, BorderLayout.SOUTH);
        f.setSize(340, 200);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }
}
