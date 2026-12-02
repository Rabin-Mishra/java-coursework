import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

// WindowListener (7 methods) vs WindowAdapter (override only what you need)
public class WindowEventsDemo {
    public static void main(String[] args) throws Exception {
        JFrame f = new JFrame("Window Events");
        f.add(new JLabel("Watch the console", SwingConstants.CENTER));
        f.setSize(260, 100);
        f.setLocationRelativeTo(null);
        f.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);   // we decide
        f.addWindowListener(new WindowAdapter() {
            public void windowOpened(WindowEvent e)    { System.out.println("windowOpened"); }
            public void windowActivated(WindowEvent e) { System.out.println("windowActivated"); }
            public void windowClosing(WindowEvent e) {
                System.out.println("windowClosing  -> saving work, then dispose()");
                f.dispose();
            }
            public void windowClosed(WindowEvent e)    { System.out.println("windowClosed"); }
        });
        f.setVisible(true);
        Thread.sleep(400);
        // simulate the user clicking the close (x) button:
        f.dispatchEvent(new WindowEvent(f, WindowEvent.WINDOW_CLOSING));
    }
}
