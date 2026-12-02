package view;

import javax.swing.*;
import java.awt.*;

public class ThankyouPageView extends AuthFrame {
    public ThankyouPageView(String title) {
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
