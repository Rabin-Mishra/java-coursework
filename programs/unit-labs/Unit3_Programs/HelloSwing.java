import javax.swing.*;

public class HelloSwing {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {      // run on the GUI thread
            JFrame f = new JFrame("Hello Swing"); // top-level window
            JLabel l = new JLabel("Welcome to Cosmos College!",
                                  SwingConstants.CENTER);
            f.add(l);                             // add a component
            f.setSize(350, 150);
            f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            f.setLocationRelativeTo(null);        // centre on screen
            f.setVisible(true);                   // show the window
        });
    }
}
