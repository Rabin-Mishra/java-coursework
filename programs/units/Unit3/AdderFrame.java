import java.awt.*;
import java.awt.event.*;

public class AdderFrame extends Frame
                        implements ActionListener {
    TextField t1 = new TextField(10);
    TextField t2 = new TextField(10);
    Label result = new Label("Result will appear here");
    Button btn = new Button("Add");

    AdderFrame() {
        super("Adder");
        setLayout(new FlowLayout());
        add(t1);  add(t2);  add(btn);  add(result);
        btn.addActionListener(this);
        addWindowListener(new WindowAdapter() {  // closable
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });
        setSize(300, 150);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        try {
            int a = Integer.parseInt(t1.getText().trim());
            int b = Integer.parseInt(t2.getText().trim());
            result.setText("Sum = " + (a + b));
        } catch (NumberFormatException ex) {
            result.setText("Enter valid integers!");
        }
    }

    public static void main(String[] args) {
        new AdderFrame();
    }
}
