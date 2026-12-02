import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

// The four ways to write an ActionListener, side by side
public class HandlerStyles extends JFrame implements ActionListener {   // style 1
    private final JLabel status = new JLabel("Click any button", SwingConstants.CENTER);

    class Handler implements ActionListener {                            // style 2: inner class
        public void actionPerformed(ActionEvent e) { show("inner class"); }
    }

    HandlerStyles() {
        super("Four Handler Styles");
        JButton b1 = new JButton("Style 1"), b2 = new JButton("Style 2"),
                b3 = new JButton("Style 3"), b4 = new JButton("Style 4");
        b1.addActionListener(this);                                      // 1. class implements listener
        b2.addActionListener(new Handler());                             // 2. separate / inner class
        b3.addActionListener(new ActionListener() {                      // 3. anonymous inner class
            public void actionPerformed(ActionEvent e) { show("anonymous class"); }
        });
        b4.addActionListener(e -> show("lambda"));                       // 4. lambda (Java 8+)
        JPanel p = new JPanel();
        p.add(b1); p.add(b2); p.add(b3); p.add(b4);
        add(p, BorderLayout.NORTH);
        add(status, BorderLayout.CENTER);
        setSize(380, 120);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent e) { show("this (frame implements ActionListener)"); }
    void show(String how) {
        status.setText("Handled by: " + how);
        System.out.println("Handled by: " + how);
    }
    public static void main(String[] args) { new HandlerStyles(); }
}
