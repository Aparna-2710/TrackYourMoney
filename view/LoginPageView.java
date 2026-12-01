package view;

import java.awt.Font;
import javax.swing.*;

public class LoginPageView extends AuthFrame {
  JLabel appLabel;
  JLabel usernameLabel;
  JLabel passwordLabel;
  public JButton loginButton;
  public JButton registerButton;
  public JTextField usernameField;
  public JPasswordField passwordField;

  public LoginPageView(String title) {
    super(title);
    mainPanel.setLayout(null);

    // App name (mainPanel is 400x600, so x/width are relative to mainPanel)
    appLabel = new JLabel("<html><center>TRACK YOUR<br>MONEY</center></html>", SwingConstants.CENTER);
    appLabel.setForeground(ThemeColors.TEXT_ON_ACCENT);
    appLabel.setFont(new Font("Arial", Font.BOLD, 38));
    appLabel.setBounds(20, 35, 360, 100);
    mainPanel.add(appLabel);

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

    // Password
    passwordLabel = new JLabel("Password:");
    passwordLabel.setForeground(ThemeColors.TEXT_ON_ACCENT);
    passwordLabel.setFont(new Font("Arial", Font.BOLD, 18));
    passwordLabel.setBounds(30, 240, 130, 40);
    mainPanel.add(passwordLabel);

    passwordField = new JPasswordField();
    passwordField.setFont(new Font("Arial", Font.PLAIN, 18));
    passwordField.setBounds(165, 240, 205, 40);
    mainPanel.add(passwordField);

    // Login Button
    loginButton = new JButton("Login");
    loginButton.setFont(new Font("Arial", Font.BOLD, 24));
    loginButton.setBackground(ThemeColors.ACCENT2);
    loginButton.setForeground(ThemeColors.TEXT_ON_ACCENT);
    loginButton.setFocusPainted(false);
    loginButton.setBounds(50, 330, 300, 48);
    mainPanel.add(loginButton);

    // Register Button
    registerButton = new JButton("New User? Register");
    registerButton.setFont(new Font("Arial", Font.BOLD, 24));
    registerButton.setBackground(ThemeColors.ACCENT2);
    registerButton.setForeground(ThemeColors.TEXT_ON_ACCENT);
    registerButton.setFocusPainted(false);
    registerButton.setBounds(50, 398, 300, 48);
    mainPanel.add(registerButton);

    setVisible(true);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
  }
}