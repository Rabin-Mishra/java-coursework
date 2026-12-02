import java.awt.BorderLayout;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

// The smallest useful Swing app: a window, a label, a button and an event
public class ClickCounter {
    private int count = 0;

    private void createAndShow() {
        JFrame frame = new JFrame("Click Counter");              // top-level window
        JLabel label = new JLabel("Clicks: 0", SwingConstants.CENTER);
        label.setFont(new Font("SansSerif", Font.BOLD, 28));
        JButton button = new JButton("Click me");

        button.addActionListener(e -> {                          // event handler (lambda)
            count++;
            label.setText("Clicks: " + count);
        });

        frame.setLayout(new BorderLayout(10, 10));               // layout manager
        frame.add(label, BorderLayout.CENTER);
        frame.add(button, BorderLayout.SOUTH);
        frame.setSize(320, 180);
        frame.setLocationRelativeTo(null);                       // centre on screen
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);    // stop the program on close
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ClickCounter().createAndShow());  // GUI on the EDT
    }
}
