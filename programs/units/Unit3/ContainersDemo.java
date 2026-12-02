import javax.swing.*;
import java.awt.*;

public class ContainersDemo {
    public static void main(String[] args) {
        JFrame f = new JFrame("Containers & Components");      // top-level container
        JPanel top = new JPanel();                              // intermediate container
        top.add(new JLabel("Name:"));                           // atomic components
        top.add(new JTextField(12));
        top.add(new JButton("OK"));

        JTextArea area = new JTextArea("scrollable text...\nline 2\nline 3\nline 4\nline 5", 4, 25);
        JScrollPane scroll = new JScrollPane(area);             // intermediate container

        f.add(top, BorderLayout.NORTH);                         // add() goes to the content pane
        f.add(scroll, BorderLayout.CENTER);
        f.setSize(380, 180);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);
        f.setVisible(true);
        System.out.println("Content pane is a " + f.getContentPane().getClass().getSimpleName()
                           + ", BorderLayout? " + (f.getContentPane().getLayout() instanceof BorderLayout));
    }
}
