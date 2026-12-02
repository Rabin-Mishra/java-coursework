import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

// Sub-menus, JCheckBoxMenuItem, JRadioButtonMenuItem and a JPopupMenu
public class NotepadMenu {
    public static void main(String[] args) {
        JFrame f = new JFrame("Cosmos Notepad");
        JTextArea area = new JTextArea();
        f.add(new JScrollPane(area));

        JMenuBar bar = new JMenuBar();
        JMenu format = new JMenu("Format");
        JCheckBoxMenuItem wrap = new JCheckBoxMenuItem("Word wrap", true);   // on/off item
        wrap.addActionListener(e -> area.setLineWrap(wrap.isSelected()));
        JMenu font = new JMenu("Font size");                                  // sub-menu
        ButtonGroup sizes = new ButtonGroup();
        for (int s : new int[]{12, 16, 20}) {
            JRadioButtonMenuItem it = new JRadioButtonMenuItem(s + " pt", s == 16);  // one-of-many
            it.addActionListener(e -> area.setFont(new Font("Monospaced", Font.PLAIN, s)));
            sizes.add(it);  font.add(it);
        }
        format.add(wrap);
        format.addSeparator();
        format.add(font);
        bar.add(new JMenu("File"));  bar.add(new JMenu("Edit"));  bar.add(format);
        f.setJMenuBar(bar);

        JPopupMenu popup = new JPopupMenu();                                  // right-click menu
        popup.add(new JMenuItem("Cut"));
        popup.add(new JMenuItem("Copy"));
        popup.add(new JMenuItem("Paste"));
        area.setComponentPopupMenu(popup);

        f.setSize(360, 220);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }
}
