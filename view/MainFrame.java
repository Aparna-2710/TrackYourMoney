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
  

  public MainFrame(String title, String nameUser) {
    setTitle(title);
    setSize(1000, 600);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    getContentPane().setBackground(new Color(255, 253, 249));
    setLayout(null);

    leftPanel = new JPanel();
    leftPanel.setBounds(0, 60, 200, 530);
    leftPanel.setLayout(null);
    leftPanel.setBackground(new Color(22, 163, 74));
    
    topPanel = new JPanel();
    topPanel.setBounds(0, 0, 1000, 60);
    topPanel.setLayout(null);
    topPanel.setBackground(new Color(225, 29, 72));
    
    dashboardButton = new JButton();
    dashboardButton.setText("Dashboard");
    dashboardButton.setBackground(new Color(22, 163, 74));
    dashboardButton.setForeground(new Color(255, 255, 255));
    dashboardButton.setFont(new Font("Arial", Font.PLAIN, 20));
    dashboardButton.setFocusPainted(false);
    dashboardButton.setBounds(0, 0, 200, 45);
    leftPanel.add(dashboardButton);

    historyButton = new JButton();
    historyButton.setText("History");
    historyButton.setBackground(new Color(22, 163, 74));
    historyButton.setForeground(new Color(255, 255, 255));
    historyButton.setFont(new Font("Arial", Font.PLAIN, 20));
    historyButton.setFocusPainted(false);
    historyButton.setBounds(0, 45, 200, 45);
    leftPanel.add(historyButton);

    addTransactionButton = new JButton();
    addTransactionButton.setText("Add Transaction");
    addTransactionButton.setBackground(new Color(22, 163, 74));
    addTransactionButton.setForeground(new Color(255, 255, 255));
    addTransactionButton.setFont(new Font("Arial", Font.PLAIN, 20));
    addTransactionButton.setFocusPainted(false);  
    addTransactionButton.setBounds(0, 90, 200, 45);
    leftPanel.add(addTransactionButton);

    modifyButton = new JButton();
    modifyButton.setText("Modify");
    modifyButton.setBackground(new Color(22, 163, 74));
    modifyButton.setForeground(new Color(255, 255, 255));
    modifyButton.setFont(new Font("Arial", Font.PLAIN, 20));
    modifyButton.setFocusPainted(false);
    modifyButton.setBounds(0, 135, 200, 45);
    leftPanel.add(modifyButton);

    logoutButton = new JButton();
    logoutButton.setText("Logout");
    logoutButton.setBackground(new Color(22, 163, 74));
    logoutButton.setForeground(new Color(255, 255, 255));
    logoutButton.setFont(new Font("Arial", Font.PLAIN, 20));
    logoutButton.setFocusPainted(false);
    logoutButton.setBounds(0, 180, 200, 45);
    leftPanel.add(logoutButton);
 

    appName = new JLabel();
    appName.setBounds(11, 16, 200, 28);
    appName.setText("TRACK YOUR MONEY");
    appName.setBackground(new Color(255, 255, 255));
    appName.setForeground(new Color(255, 255, 255));
    appName.setFont(new Font("Arial", Font.PLAIN, 17));
    topPanel.add(appName);

    userName = new JLabel();
    userName.setBounds(870, 16, 200, 28);
    userName.setText(nameUser);
    userName.setBackground(new Color(225, 29, 72));
    userName.setForeground(new Color(255, 255, 255));
    userName.setFont(new Font("Arial", Font.PLAIN, 17));
    topPanel.add(userName);

    //Attach button listeners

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
