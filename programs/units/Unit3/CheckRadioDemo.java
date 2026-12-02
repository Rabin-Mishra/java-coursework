import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

// JCheckBox vs JRadioButton, reacting immediately with ItemListener
public class CheckRadioDemo {
    public static void main(String[] args) {
        JFrame f = new JFrame("JCheckBox vs JRadioButton");
        JLabel text = new JLabel("Cosmos College", SwingConstants.CENTER);
        JCheckBox bold = new JCheckBox("Bold");          // independent
        JCheckBox italic = new JCheckBox("Italic");
        JRadioButton small = new JRadioButton("Small", true);   // one of many
        JRadioButton large = new JRadioButton("Large");
        ButtonGroup size = new ButtonGroup();
        size.add(small);  size.add(large);

        ItemListener update = e -> {
            int style = (bold.isSelected() ? Font.BOLD : 0) | (italic.isSelected() ? Font.ITALIC : 0);
            int pt = large.isSelected() ? 26 : 14;
            text.setFont(new Font("Serif", style, pt));
            System.out.println("ItemEvent from " + ((AbstractButton) e.getItem()).getText()
                + (e.getStateChange() == ItemEvent.SELECTED ? " SELECTED" : " DESELECTED"));
        };
        for (AbstractButton b : new AbstractButton[]{bold, italic, small, large})
            b.addItemListener(update);

        JPanel options = new JPanel();
        options.add(bold); options.add(italic); options.add(small); options.add(large);
        f.add(options, BorderLayout.NORTH);
        f.add(text, BorderLayout.CENTER);
        f.setSize(360, 150);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }
}
