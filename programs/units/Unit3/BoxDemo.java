import javax.swing.*;

public class BoxDemo {
    public static void main(String[] args) {
        JFrame f = new JFrame("BoxLayout");
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));   // one column
        p.add(new JLabel("Choose a unit:"));
        p.add(Box.createVerticalStrut(10));                // fixed gap
        p.add(new JButton("Unit 1 - Basics"));
        p.add(Box.createVerticalStrut(5));
        p.add(new JButton("Unit 2 - OOP"));
        p.add(Box.createVerticalStrut(5));
        p.add(new JButton("Unit 3 - GUI"));
        p.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        f.add(p);
        f.pack();
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }
}
