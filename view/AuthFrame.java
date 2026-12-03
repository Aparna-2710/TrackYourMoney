package view;

import java.awt.CardLayout;

import javax.swing.JFrame;
import javax.swing.JPanel;

public class AuthFrame extends JFrame {
    public CardLayout cardLayout = new CardLayout();
    public JPanel container = new JPanel(cardLayout);

    public AuthFrame(String title) {
        setTitle(title);
        setSize(1000, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLocationRelativeTo(null);
        add(container);
        setVisible(true);
    }
    
}
