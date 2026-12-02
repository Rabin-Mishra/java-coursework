import javax.swing.*;
import java.awt.*;
import java.io.File;

public class FileChooserDemo {
    public static void main(String[] args) {
        JFrame f = new JFrame("File Chooser");
        JLabel status = new JLabel("No file chosen", SwingConstants.CENTER);
        JButton open = new JButton("Open file...");
        open.addActionListener(e -> {
            JFileChooser fc = new JFileChooser(new File("."));
            int r = fc.showOpenDialog(f);                      // modal dialog
            if (r == JFileChooser.APPROVE_OPTION)
                status.setText("Chosen: " + fc.getSelectedFile().getName());
            else
                status.setText("Cancelled by user");
        });
        f.add(open, BorderLayout.NORTH);
        f.add(status, BorderLayout.CENTER);
        f.setSize(300, 120);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }
}
