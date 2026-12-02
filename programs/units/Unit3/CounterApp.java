import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CounterApp extends JFrame
                        implements ActionListener {
    private int count = 0;
    private JLabel label  = new JLabel("Count: 0");
    private JButton plus  = new JButton("+1");
    private JButton reset = new JButton("Reset");

    CounterApp() {
        super("Counter");
        setLayout(new FlowLayout());
        add(label);  add(plus);  add(reset);
        plus.addActionListener(this);  // register
        reset.addActionListener(this);
        setSize(260, 100);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {  // handler
        if (e.getSource() == plus) count++; // who?
        else count = 0;
        label.setText("Count: " + count);
        System.out.println("source=" + ((JButton) e.getSource()).getText()
                           + "  command=" + e.getActionCommand() + "  count=" + count);
    }

    public static void main(String[] args) {
        new CounterApp();
    }
}
