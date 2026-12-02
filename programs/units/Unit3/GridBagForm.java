import javax.swing.*;
import java.awt.*;

// A fuller GridBagLayout form: spans, weights, anchor and a tall text area
public class GridBagForm {
    static GridBagConstraints at(int x, int y, int w, int h, double wx, double wy) {
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = x; c.gridy = y; c.gridwidth = w; c.gridheight = h;
        c.weightx = wx; c.weighty = wy;
        c.insets = new Insets(4, 6, 4, 6);
        c.fill = GridBagConstraints.BOTH;
        return c;
    }
    public static void main(String[] args) {
        JFrame f = new JFrame("Feedback Form - GridBagLayout");
        JPanel p = new JPanel(new GridBagLayout());

        p.add(new JLabel("Name"),    at(0, 0, 1, 1, 0, 0));
        p.add(new JTextField(15),    at(1, 0, 2, 1, 1, 0));   // spans 2 columns
        p.add(new JLabel("Email"),   at(0, 1, 1, 1, 0, 0));
        p.add(new JTextField(15),    at(1, 1, 2, 1, 1, 0));
        p.add(new JLabel("Comment"), at(0, 2, 1, 1, 0, 0));
        p.add(new JScrollPane(new JTextArea(4, 15)), at(1, 2, 2, 2, 1, 1)); // 2 rows tall, grows
        GridBagConstraints lab = at(0, 3, 1, 1, 0, 0);
        lab.anchor = GridBagConstraints.NORTHWEST;  lab.fill = GridBagConstraints.NONE;
        p.add(new JLabel("(max 200)"), lab);
        p.add(new JButton("Clear"),  at(1, 4, 1, 1, 0.5, 0));
        p.add(new JButton("Send"),   at(2, 4, 1, 1, 0.5, 0));

        f.add(p);
        f.setSize(380, 260);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }
}
