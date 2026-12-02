import javax.swing.*;
import java.awt.*;

public class GridBagDemo {
    public static void main(String[] args) {
        JFrame f = new JFrame("GridBagLayout");
        f.setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(5, 5, 5, 5);        // padding
        c.fill = GridBagConstraints.HORIZONTAL;   // stretch

        c.gridx = 0; c.gridy = 0;  f.add(new JLabel("Username"), c);
        c.gridx = 1;               f.add(new JTextField(12), c);
        c.gridx = 0; c.gridy = 1;  f.add(new JLabel("Password"), c);
        c.gridx = 1;               f.add(new JPasswordField(12), c);

        c.gridx = 0; c.gridy = 2;
        c.gridwidth = 2;                          // span 2 columns
        f.add(new JButton("Login"), c);

        f.pack();                                 // size to fit
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }
}
