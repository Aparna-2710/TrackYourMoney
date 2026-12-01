package view;

import java.awt.Font;
import javax.swing.*;

public class RegisterPageView extends AuthFrame {
    JLabel registerLabel;
    JLabel usernameLabel;
    JLabel dobLabel;
    JLabel phoneLabel;
    JLabel passwordLabel;
    public JTextField usernameField;
    public JTextField dobField;
    public JTextField phoneField;  
    public JTextField passwordField;
    public JButton registerButton;
    public JButton loginButton;

    public RegisterPageView(String title) {
        super(title);
        mainPanel.setLayout(null);

        // Register Label
        registerLabel = new JLabel("Register", SwingConstants.CENTER);
        registerLabel.setForeground(ThemeColors.TEXT_ON_ACCENT);
        registerLabel.setFont(new Font("Arial", Font.BOLD, 38));
        registerLabel.setBounds(20, 35, 360, 100);
        mainPanel.add(registerLabel);

        // Username
        usernameLabel = new JLabel("User name:");
        usernameLabel.setForeground(ThemeColors.TEXT_ON_ACCENT);
        usernameLabel.setFont(new Font("Arial", Font.BOLD, 18));
        usernameLabel.setBounds(30, 175, 130, 40);
        mainPanel.add(usernameLabel);

        usernameField = new JTextField();
        usernameField.setFont(new Font("Arial", Font.PLAIN, 18));
        usernameField.setBounds(165, 175, 205, 40);
        mainPanel.add(usernameField);

        // Date of Birth
        dobLabel = new JLabel("Date of Birth:");
        dobLabel.setForeground(ThemeColors.TEXT_ON_ACCENT); 
        dobLabel.setFont(new Font("Arial", Font.BOLD, 18));
        dobLabel.setBounds(30, 235, 130, 40);
        mainPanel.add(dobLabel);

        dobField = new JTextField();
        dobField.setFont(new Font("Arial", Font.PLAIN, 18));
        dobField.setBounds(165, 235, 205, 40);
        mainPanel.add(dobField);

        // Phone
        phoneLabel = new JLabel("Phone:");
        phoneLabel.setForeground(ThemeColors.TEXT_ON_ACCENT);
        phoneLabel.setFont(new Font("Arial", Font.BOLD, 18));
        phoneLabel.setBounds(30, 295, 130, 40);
        mainPanel.add(phoneLabel);

        phoneField = new JTextField();
        phoneField.setFont(new Font("Arial", Font.PLAIN, 18));
        phoneField.setBounds(165, 295, 205, 40);
        mainPanel.add(phoneField);

        // Password
        passwordLabel = new JLabel("Password:");
        passwordLabel.setForeground(ThemeColors.TEXT_ON_ACCENT);
        passwordLabel.setFont(new Font("Arial", Font.BOLD, 18));
        passwordLabel.setBounds(30, 355, 130, 40);
        mainPanel.add(passwordLabel);

        passwordField = new JTextField();
        passwordField.setFont(new Font("Arial", Font.PLAIN, 18));
        passwordField.setBounds(165, 355, 205, 40);
        mainPanel.add(passwordField);

        // Register Button
        registerButton = new JButton("Register");
        registerButton.setBackground(ThemeColors.ACCENT2);
        registerButton.setForeground(ThemeColors.TEXT_ON_ACCENT);
        registerButton.setFont(new Font("Arial", Font.BOLD, 18));
        registerButton.setBounds(100, 425, 205, 40);
        mainPanel.add(registerButton);

        // Login Button
        loginButton = new JButton("Back to Login");
        loginButton.setBackground(ThemeColors.ACCENT2);
        loginButton.setForeground(ThemeColors.TEXT_ON_ACCENT);
        loginButton.setFont(new Font("Arial", Font.BOLD, 18));
        loginButton.setBounds(100, 485, 205, 40);
        mainPanel.add(loginButton);

        setVisible(true);
    }

    
    

    
}
