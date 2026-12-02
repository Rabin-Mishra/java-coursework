import javax.swing.*;

public class DialogDemo {
    public static void main(String[] args) {
        // 1. INPUT dialog - returns the typed String (or null)
        String name = JOptionPane.showInputDialog("Enter your name:");

        // 2. CONFIRM dialog - returns YES_OPTION / NO_OPTION
        int ans = JOptionPane.showConfirmDialog(null,
                "Register " + name + " for Java?", "Confirm",
                JOptionPane.YES_NO_OPTION);

        // 3. MESSAGE dialog
        if (ans == JOptionPane.YES_OPTION)
            JOptionPane.showMessageDialog(null, "Registered!",
                    "Success", JOptionPane.INFORMATION_MESSAGE);
        else
            JOptionPane.showMessageDialog(null, "Cancelled",
                    "Info", JOptionPane.WARNING_MESSAGE);
        System.out.println("name = " + name + ", answer = " + (ans == JOptionPane.YES_OPTION ? "YES" : "NO"));
    }
}
