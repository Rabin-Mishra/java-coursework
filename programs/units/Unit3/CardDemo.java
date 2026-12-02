import javax.swing.*;
import java.awt.*;

// Bonus layout: CardLayout shows one "card" (panel) at a time, like a wizard
public class CardDemo {
    public static void main(String[] args) {
        JFrame f = new JFrame("CardLayout");
        CardLayout cards = new CardLayout();
        JPanel deck = new JPanel(cards);
        deck.add(new JLabel("Step 1: Personal details", SwingConstants.CENTER), "1");
        deck.add(new JLabel("Step 2: Academic details", SwingConstants.CENTER), "2");
        deck.add(new JLabel("Step 3: Confirm", SwingConstants.CENTER), "3");

        JButton next = new JButton("Next");
        next.addActionListener(e -> cards.next(deck));         // flip to next card
        f.add(deck, BorderLayout.CENTER);
        f.add(next, BorderLayout.SOUTH);
        f.setSize(280, 140);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }
}
