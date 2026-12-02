import javax.swing.*;
import java.awt.*;

public class FlowDemo {
    public static void main(String[] args) {
        JFrame f = new JFrame("FlowLayout");
        // alignment, horizontal gap, vertical gap
        f.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));
        for (int i = 1; i <= 5; i++)
            f.add(new JButton("Button " + i));
        f.setSize(320, 140);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }
}
