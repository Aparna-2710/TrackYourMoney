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




