import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MouseKeyDemo {
    public static void main(String[] args) {
        JFrame f = new JFrame("Mouse & Key Events");
        JLabel status = new JLabel("Click inside, or type a key");
        f.add(status, BorderLayout.SOUTH);

        f.addMouseListener(new MouseAdapter() {   // adapter class
            public void mouseClicked(MouseEvent e) {
                status.setText("Clicked at x=" + e.getX()
                               + ", y=" + e.getY());
            }
        });
        f.addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                status.setText("Key pressed: " + e.getKeyChar());
            }
        });
        f.setSize(350, 200);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}
