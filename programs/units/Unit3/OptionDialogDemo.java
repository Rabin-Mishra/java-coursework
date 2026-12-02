import javax.swing.*;

public class OptionDialogDemo {
    public static void main(String[] args) {
        String[] tracks = {"Cloud", "DevOps", "AI"};
        int choice = JOptionPane.showOptionDialog(null,
                "Which elective track interests you?",      // message
                "Elective",                                  // title
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null, tracks, tracks[0]);                    // custom buttons
        System.out.println("Chosen index " + choice + " -> " + (choice >= 0 ? tracks[choice] : "closed"));
    }
}
