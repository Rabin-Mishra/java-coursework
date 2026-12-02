import javax.swing.*;

public class MenuDemo {
    public static void main(String[] args) {
        JFrame f = new JFrame("Menu Demo");
        JMenuBar bar = new JMenuBar();             // 1. menu bar
        JMenu file = new JMenu("File");            // 2. menus
        JMenu help = new JMenu("Help");
        JMenuItem open  = new JMenuItem("Open");   // 3. items
        JMenuItem exit  = new JMenuItem("Exit");
        JMenuItem about = new JMenuItem("About");

        file.add(open);
        file.addSeparator();                       // divider line
        file.add(exit);
        help.add(about);
        bar.add(file);  bar.add(help);
        f.setJMenuBar(bar);                        // 4. attach

        exit.addActionListener(e -> System.exit(0));
        about.addActionListener(e -> JOptionPane.showMessageDialog(
                f, "Notepad v1.0 - Cosmos College"));
        f.setSize(350, 200);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }
}
