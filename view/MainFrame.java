package view;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

  public JPanel leftPanel;
  public JPanel topPanel;
  private JLabel appName;
  private JLabel userName;
  public JButton dashboardButton;
  public JButton historyButton;
  public JButton addTransactionButton;
  public JButton modifyButton;
  public JButton logoutButton;

  //For displaying different views in the content area
  public CardLayout cardLayout = new CardLayout();
  public JPanel contentPanel = new JPanel(cardLayout);
  

  public MainFrame(String title, String nameUser) {
    setTitle(title);
    setSize(1000, 600);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    getContentPane().setBackground(ThemeColors.CREAM_BACKGROUND);
    setLayout(null);

    leftPanel = new JPanel();
    leftPanel.setBounds(0, 60, 200, 530);
    leftPanel.setLayout(null);
    leftPanel.setBackground(ThemeColors.ACCENT1);
    
    topPanel = new JPanel();
    topPanel.setBounds(0, 0, 1000, 60);
    topPanel.setLayout(null);
    topPanel.setBackground(ThemeColors.ACCENT2);
    
    dashboardButton = new JButton();
    dashboardButton.setText("Dashboard");
    dashboardButton.setBackground(ThemeColors.ACCENT1);
    dashboardButton.setForeground(ThemeColors.TEXT_ON_ACCENT);
    dashboardButton.setFont(new Font("Arial", Font.PLAIN, 20));
    dashboardButton.setFocusPainted(false);
    dashboardButton.setBounds(0, 0, 200, 45);
    leftPanel.add(dashboardButton);

    historyButton = new JButton();
    historyButton.setText("History");
    historyButton.setBackground(ThemeColors.ACCENT1);
    historyButton.setForeground(ThemeColors.TEXT_ON_ACCENT);
    historyButton.setFont(new Font("Arial", Font.PLAIN, 20));
    historyButton.setFocusPainted(false);
    historyButton.setBounds(0, 45, 200, 45);
    leftPanel.add(historyButton);

    addTransactionButton = new JButton();
    addTransactionButton.setText("Add Transaction");
    addTransactionButton.setBackground(ThemeColors.ACCENT1);
    addTransactionButton.setForeground(ThemeColors.TEXT_ON_ACCENT);
    addTransactionButton.setFont(new Font("Arial", Font.PLAIN, 20));
    addTransactionButton.setFocusPainted(false);  
    addTransactionButton.setBounds(0, 90, 200, 45);
    leftPanel.add(addTransactionButton);

    modifyButton = new JButton();
    modifyButton.setText("Modify");
    modifyButton.setBackground(ThemeColors.ACCENT1);
    modifyButton.setForeground(ThemeColors.TEXT_ON_ACCENT);
    modifyButton.setFont(new Font("Arial", Font.PLAIN, 20));
    modifyButton.setFocusPainted(false);
    modifyButton.setBounds(0, 135, 200, 45);
    leftPanel.add(modifyButton);

    logoutButton = new JButton();
    logoutButton.setText("Logout");
    logoutButton.setBackground(ThemeColors.ACCENT1);
    logoutButton.setForeground(ThemeColors.TEXT_ON_ACCENT);
    logoutButton.setFont(new Font("Arial", Font.PLAIN, 20));
    logoutButton.setFocusPainted(false);
    logoutButton.setBounds(0, 180, 200, 45);
    leftPanel.add(logoutButton);
 

    appName = new JLabel();
    appName.setBounds(11, 16, 200, 28);
    appName.setText("TRACK YOUR MONEY");
    appName.setBackground(ThemeColors.BACKGROUND);
    appName.setForeground(ThemeColors.TEXT_ON_ACCENT);
    appName.setFont(new Font("Arial", Font.PLAIN, 17));
    topPanel.add(appName);

    userName = new JLabel();
    userName.setBounds(870, 16, 200, 28);
    userName.setText(nameUser);
    userName.setBackground(ThemeColors.ACCENT2);
    userName.setForeground(ThemeColors.TEXT_ON_ACCENT);
    userName.setFont(new Font("Arial", Font.PLAIN, 17));
    topPanel.add(userName);

    //Content Panel for displaying different views
    contentPanel.setBounds(200, 60, 785, 500);
    this.add(contentPanel);

    this.add(topPanel);
    this.add(leftPanel);
    setLocationRelativeTo(null);
    setVisible(true);    
    
  }
  /*public static void main(String[] args) {
    SwingUtilities.invokeLater(() -> {
      MainFrame frame = new MainFrame("MainFrame", "Aparna");
      
   });
   
  }
   */
}
