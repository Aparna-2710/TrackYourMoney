package view;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

  private JPanel leftPanel;
  private JPanel topPanel;
  private JLabel appName;
  private JLabel userName;
  private JButton button1;
  private JButton button2;
  private JButton button3;
  private JButton button4;
  private JButton button5;
  private JButton button6;
  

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
    
    button1 = new JButton();
    button1.setText("Dashboard");
    button1.setBackground(new Color(22, 163, 74));
    button1.setForeground(new Color(255, 255, 255));
    button1.setFont(new Font("Arial", Font.PLAIN, 20));
    button1.setBounds(0, 0, 200, 45);
    leftPanel.add(button1);

    button2 = new JButton();
    button2.setText("History");
    button2.setBackground(new Color(22, 163, 74));
    button2.setForeground(new Color(255, 255, 255));
    button2.setFont(new Font("Arial", Font.PLAIN, 20));
    button2.setBounds(0, 45, 200, 45);
    leftPanel.add(button2);

    button3 = new JButton();
    button3.setText("Add Transaction");
    button3.setBackground(new Color(22, 163, 74));
    button3.setForeground(new Color(255, 255, 255));
    button3.setFont(new Font("Arial", Font.PLAIN, 20));
    button3.setBounds(0, 90, 200, 45);
    leftPanel.add(button3);

    button4 = new JButton();
    button4.setText("Modify");
    button4.setBackground(new Color(22, 163, 74));
    button4.setForeground(new Color(255, 255, 255));
    button4.setFont(new Font("Arial", Font.PLAIN, 20));
    button4.setBounds(0, 135, 200, 45);
    leftPanel.add(button4);

    button5 = new JButton();
    button5.setText("Borrow / Lent");
    button5.setBackground(new Color(22, 163, 74));
    button5.setForeground(new Color(255, 255, 255));
    button5.setFont(new Font("Arial", Font.PLAIN, 20));
    button5.setBounds(0, 180, 200, 45);
    leftPanel.add(button5);

    button6 = new JButton();
    button6.setText("Logout");
    button6.setBackground(new Color(22, 163, 74));
    button6.setForeground(new Color(255, 255, 255));
    button6.setFont(new Font("Arial", Font.PLAIN, 20));
    button6.setBounds(0, 225, 200, 45);
    leftPanel.add(button6);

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
  public static void main(String[] args) {
    SwingUtilities.invokeLater(() -> {
      MainFrame frame = new MainFrame("MainFrame", "Aparna");
      
   });
  }
}
