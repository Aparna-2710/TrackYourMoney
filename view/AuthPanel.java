package view;

import java.awt.Font;
import java.awt.Component;
import javax.swing.*;

public class AuthPanel extends JPanel {
    public JPanel mainPanel;
    
    public AuthPanel(String title) {

        mainPanel = new JPanel();
        mainPanel.setBackground(ThemeColors.ACCENT1);
        mainPanel.setBounds(300, 0, 400, 600);
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        add(mainPanel);

        setSize(1000, 600);
        setLayout(null);
        setBackground(ThemeColors.BACKGROUND);
       
    }   
}




