import javax.swing.*;
import java.awt.*;

public class CustomDialogDemo {
    public static void main(String[] args) {
        JFrame f = new JFrame("Main Frame");
        JButton open = new JButton("Open Settings");
        f.setLayout(new FlowLayout());
        f.add(open);

        open.addActionListener(e -> {
            JDialog d = new JDialog(f, "Settings", true); // modal
            d.setLayout(new FlowLayout());
            d.add(new JCheckBox("Dark mode"));
            JButton ok = new JButton("OK");
            ok.addActionListener(ev -> d.dispose());     // close
            d.add(ok);
            d.setSize(220, 110);
            d.setLocationRelativeTo(f);
            d.setVisible(true);   // blocks until closed (modal)
            System.out.println("Dialog closed - control returns here");
        });
        f.setSize(340, 220);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }
}
