import javax.swing.*;
import java.awt.*;

public class GridDemo {
    public static void main(String[] args) {
        JFrame f = new JFrame("GridLayout - Keypad");
        f.setLayout(new GridLayout(4, 3, 5, 5)); // rows, cols, gaps
        String[] keys = {"7", "8", "9", "4", "5", "6",
                         "1", "2", "3", "*", "0", "#"};
        for (String k : keys)
            f.add(new JButton(k));
        f.setSize(240, 260);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }
}
