import javax.swing.*;
import java.awt.*;

public class ColorButtons {
    public static void main(String[] args) {
        JFrame f = new JFrame("RED / GREEN");
        JButton red   = new JButton("RED");
        JButton green = new JButton("GREEN");
        red.setOpaque(true);  green.setOpaque(true);

        red.addActionListener(e -> {
            green.setBackground(Color.RED);
            System.out.println("RED button clicked");
        });
        green.addActionListener(e -> {
            red.setBackground(Color.GREEN);
            System.out.println("GREEN button clicked");
        });

        f.setLayout(new FlowLayout());
        f.add(red);  f.add(green);
        f.setSize(260, 100);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }
}
