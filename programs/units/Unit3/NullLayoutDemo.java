import javax.swing.*;

public class NullLayoutDemo {
    public static void main(String[] args) {
        JFrame f = new JFrame("null layout");
        f.setLayout(null);                       // absolute positioning
        JButton ok = new JButton("OK");
        JButton cancel = new JButton("Cancel");
        ok.setBounds(30, 40, 90, 30);            // x, y, width, height
        cancel.setBounds(150, 40, 100, 30);
        f.add(ok);  f.add(cancel);
        f.setSize(300, 150);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }
}
