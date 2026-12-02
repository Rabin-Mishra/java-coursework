import javax.swing.*;
import java.awt.*;

public class ControlsDemo {
    public static void main(String[] args) {
        JFrame f = new JFrame("Student Registration");
        JPanel p = new JPanel(new GridLayout(0, 2, 8, 8));

        JTextField name = new JTextField();
        JRadioButton male = new JRadioButton("Male");
        JRadioButton female = new JRadioButton("Female");
        ButtonGroup g = new ButtonGroup(); // one choice
        g.add(male);  g.add(female);
        JPanel gender = new JPanel();
        gender.add(male);  gender.add(female);

        String[] items = {"BE Computer", "BE IT",
                          "BE Software"};
        JComboBox<String> prog = new JComboBox<>(items);
        JCheckBox hostel = new JCheckBox("Needs hostel");
        JButton submit = new JButton("Submit");
        JTextArea out = new JTextArea(3, 20);

        p.add(new JLabel("Name:"));       p.add(name);
        p.add(new JLabel("Gender:"));     p.add(gender);
        p.add(new JLabel("Programme:"));  p.add(prog);
        p.add(hostel);                    p.add(submit);

        submit.addActionListener(e -> out.setText(
            name.getText() + " | "
            + (male.isSelected() ? "Male" : "Female") + " | "
            + prog.getSelectedItem() + " | hostel="
            + hostel.isSelected()));

        f.add(p, BorderLayout.NORTH);
        f.add(new JScrollPane(out), BorderLayout.CENTER);
        f.pack();
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }
}
