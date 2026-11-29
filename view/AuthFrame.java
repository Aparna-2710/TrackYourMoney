package view;

import java.awt.Font;
import java.awt.Component;
import javax.swing.*;

public class AuthFrame extends JFrame {
    public JPanel mainPanel;
    
    public AuthFrame(String title) {

        mainPanel = new JPanel();
        mainPanel.setBackground(ThemeColors.ACCENT1);
        mainPanel.setBounds(300, 0, 400, 600);
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        add(mainPanel);

        setTitle(title);
        setSize(1000, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setResizable(false);
        setBackground(ThemeColors.BACKGROUND);
        setLocationRelativeTo(null);
        
    }   
}

class ThankYouPage extends AuthFrame {
    public ThankYouPage(String title) {
        super("Track Your Money - Thank You");
        JLabel thankYouLabel = new JLabel("Thank You", SwingConstants.CENTER);
        JLabel messageLabel = new JLabel(
            "<html><center>for using<br>our application!</center></html>",
            SwingConstants.CENTER 
        );

        thankYouLabel.setFont(new Font("Arial", Font.BOLD, 50));
        thankYouLabel.setForeground(ThemeColors.TEXT_ON_ACCENT);
        messageLabel.setFont(new Font("Arial", Font.BOLD, 30));
        messageLabel.setForeground(ThemeColors.TEXT_ON_ACCENT);

        thankYouLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        messageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        mainPanel.add(Box.createVerticalGlue());
        mainPanel.add(thankYouLabel);
        mainPanel.add(Box.createVerticalStrut(10));
        mainPanel.add(messageLabel);
        mainPanel.add(Box.createVerticalGlue());
        mainPanel.add(Box.createVerticalStrut(40)); // extra space below shifts the group up

        setVisible(true);
    }
}


