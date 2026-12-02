import javax.swing.*;

public class SwingHierarchy {
    static void chain(Class<?> c) {
        StringBuilder sb = new StringBuilder(c.getSimpleName());
        for (Class<?> p = c.getSuperclass(); p != null; p = p.getSuperclass())
            sb.append("  ->  ").append(p.getName().replace("java.awt.", "awt.").replace("javax.swing.", "swing."));
        System.out.println(sb);
    }
    public static void main(String[] args) {
        chain(JFrame.class);
        chain(JDialog.class);
        chain(JPanel.class);
        chain(JButton.class);
        chain(JCheckBox.class);
        chain(JRadioButton.class);
        chain(JTextField.class);
        chain(JPasswordField.class);
        chain(JLabel.class);
    }
}
