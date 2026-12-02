import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TooltipDemo {
    public static void main(String[] args) {
        JFrame f = new JFrame("Tooltips & Shortcuts");
        JButton save = new JButton("Save");
        save.setToolTipText("Save the file (Ctrl+S)");  // tooltip
        save.setMnemonic(KeyEvent.VK_S);                // Alt+S

        JMenuBar bar = new JMenuBar();
        JMenu file = new JMenu("File");
        file.setMnemonic(KeyEvent.VK_F);                // Alt+F
        JMenuItem item = new JMenuItem("Save");
        item.setAccelerator(KeyStroke.getKeyStroke(
            KeyEvent.VK_S, InputEvent.CTRL_DOWN_MASK)); // Ctrl+S
        item.setToolTipText("Writes the file to disk");
        file.add(item);  bar.add(file);
        f.setJMenuBar(bar);
        f.setLayout(new FlowLayout());
        f.add(save);
        f.setSize(300, 150);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }
}
