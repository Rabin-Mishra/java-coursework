import java.awt.*;
import java.awt.event.*;

public class HelloAWT extends Frame {
    HelloAWT() {
        super("Hello AWT");
        add(new Label("An AWT window", Label.CENTER));
        setSize(300, 150);
        // AWT frames do NOT close by default -> handle it ourselves
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });
        setVisible(true);
    }
    public static void main(String[] args) {
        new HelloAWT();
    }
}
