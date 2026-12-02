import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

// A registration form: panels + three layout managers + several controls
public class StudentForm {
    private final JFrame frame = new JFrame("Student Registration");
    private final JTextField nameField = new JTextField(15);
    private final JComboBox<String> programBox =
            new JComboBox<>(new String[] {"BE IT", "BE Computer", "BE Software"});
    private final JCheckBox hostelBox = new JCheckBox("Needs hostel");
    private final JTextArea output = new JTextArea(6, 30);

    private void createAndShow() {
        JPanel form = new JPanel(new GridLayout(3, 2, 8, 8));   // 3 rows x 2 columns
        form.add(new JLabel("Name:"));
        form.add(nameField);
        form.add(new JLabel("Program:"));
        form.add(programBox);
        form.add(new JLabel(""));
        form.add(hostelBox);

        JButton clear = new JButton("Clear");
        JButton save = new JButton("Save");
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttons.add(clear);
        buttons.add(save);

        save.addActionListener(e -> saveStudent());
        clear.addActionListener(e -> output.setText(""));

        output.setEditable(false);
        JPanel root = new JPanel(new BorderLayout(10, 10));      // north / centre / south
        root.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        root.add(form, BorderLayout.NORTH);
        root.add(new JScrollPane(output), BorderLayout.CENTER);
        root.add(buttons, BorderLayout.SOUTH);

        frame.setContentPane(root);
        frame.pack();                                            // size to fit contents
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    private void saveStudent() {
        String name = nameField.getText().trim();
        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "Please enter a name",
                    "Missing data", JOptionPane.WARNING_MESSAGE);
            return;
        }
        output.append(name + " | " + programBox.getSelectedItem()
                + " | hostel: " + (hostelBox.isSelected() ? "yes" : "no") + "\n");
        nameField.setText("");
        nameField.requestFocus();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StudentForm().createAndShow());
    }
}
