import javax.swing.*;
import java.awt.*;
import java.util.Arrays;

// JPasswordField, JList (multi-select), JSlider, JTextArea
public class MoreControls {
    public static void main(String[] args) {
        JFrame f = new JFrame("More Swing Controls");
        JTextField user = new JTextField(10);
        JPasswordField pass = new JPasswordField(10);
        JList<String> electives = new JList<>(new String[]{"Cloud Computing", "Data Mining", "DevOps", "AI"});
        electives.setVisibleRowCount(4);
        JSlider sem = new JSlider(1, 8, 1);             // min, max, value
        sem.setMajorTickSpacing(1);
        sem.setPaintTicks(true);  sem.setPaintLabels(true);
        JTextArea out = new JTextArea(3, 30);
        JButton show = new JButton("Show");

        show.addActionListener(e -> {
            char[] pw = pass.getPassword();             // char[], not String (safer)
            out.setText("User: " + user.getText() + "  (password length " + pw.length + ")\n"
                + "Electives: " + electives.getSelectedValuesList() + "\n"
                + "Semester: " + sem.getValue());
            Arrays.fill(pw, '0');                       // wipe the password from memory
        });

        JPanel top = new JPanel(new GridLayout(2, 2, 5, 5));
        top.add(new JLabel("Username:")); top.add(user);
        top.add(new JLabel("Password:")); top.add(pass);
        JPanel mid = new JPanel(new BorderLayout(5, 5));
        mid.add(new JScrollPane(electives), BorderLayout.WEST);
        mid.add(sem, BorderLayout.CENTER);
        mid.add(show, BorderLayout.SOUTH);
        JPanel root = new JPanel(new BorderLayout(8, 8));
        root.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        root.add(top, BorderLayout.NORTH);
        root.add(mid, BorderLayout.CENTER);
        root.add(new JScrollPane(out), BorderLayout.SOUTH);
        f.add(root);
        f.pack();
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }
}
