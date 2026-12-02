import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

// Lab exercise 4: MouseMotionAdapter + MouseAdapter on a JPanel
public class MouseTracker {
    public static void main(String[] args) {
        JFrame f = new JFrame("Mouse Tracker");
        JPanel canvas = new JPanel();
        JLabel status = new JLabel(" Move the mouse...");
        Color[] colours = {new Color(255, 248, 220), new Color(220, 240, 255), new Color(225, 250, 225)};
        int[] k = {0};

        canvas.addMouseMotionListener(new MouseMotionAdapter() {
            public void mouseMoved(MouseEvent e) {
                status.setText(" Mouse at (" + e.getX() + ", " + e.getY() + ")");
            }
        });
        canvas.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                k[0] = (k[0] + 1) % colours.length;
                canvas.setBackground(colours[k[0]]);
                System.out.println("click -> colour " + k[0]);
            }
        });
        f.add(canvas, BorderLayout.CENTER);
        f.add(status, BorderLayout.SOUTH);
        f.setSize(320, 200);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }
}
