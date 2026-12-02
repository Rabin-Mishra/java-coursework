import javax.swing.*;
import java.awt.*;

public class FrameMethods {
    public static void main(String[] args) {
        JFrame f = new JFrame("My Application");           // title bar text
        JMenuBar bar = new JMenuBar();
        bar.add(new JMenu("File")); bar.add(new JMenu("Edit")); bar.add(new JMenu("Help"));
        f.setJMenuBar(bar);                                 // menu bar
        JLabel msg = new JLabel("content pane (where add() puts components)", SwingConstants.CENTER);
        f.getContentPane().setBackground(new Color(255, 250, 220));
        f.add(msg);                                         // same as f.getContentPane().add(msg)
        f.setSize(380, 180);
        f.setResizable(false);                              // lock the size
        f.setLocationRelativeTo(null);                      // centre on screen
        f.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);// x closes only this window
        f.setVisible(true);                                 // always last
        System.out.println("title      = " + f.getTitle());
        System.out.println("size       = " + f.getWidth() + " x " + f.getHeight());
        System.out.println("resizable  = " + f.isResizable());
        System.out.println("close op   = " + (f.getDefaultCloseOperation() == JFrame.DISPOSE_ON_CLOSE ? "DISPOSE_ON_CLOSE" : "?"));
        System.out.println("layout is BorderLayout? " + (f.getContentPane().getLayout() instanceof BorderLayout));
    }
}
