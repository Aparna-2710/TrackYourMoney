package view;

import javax.swing.*;
import java.awt.*;

public class Dashboard extends MainFrame {

  private JPanel dashboardPanel;
  private JPanel balancePanel;
  private JPanel expensePanel;
  private JPanel incomePanel;

  private JLabel balanceLabel;
  private JLabel forLabel;
  private JComboBox<String> monthComboBox;
  private JComboBox<String> yearComboBox;

  private JLabel expenseTotalLabel;
  private JLabel foodLabel;
  private JLabel rentLabel;
  private JLabel healthLabel;
  private JLabel transportLabel;
  private JLabel lentLabel;
  private JLabel expenseOthersLabel;

  private JLabel incomeTotalLabel;
  private JLabel salaryLabel;
  private JLabel partTimeLabel;
  private JLabel borrowedLabel;
  private JLabel incomeOthersLabel;

  private static final Color BG_CREAM = new Color(255, 253, 249);
  private static final Color PANEL_PINK = new Color(254, 232, 237);   // #FEE8ED
  private static final Color CARD_MINT = new Color(230, 239, 234);    // #E6EFEA
  private static final Color PANEL_BORDER = new Color(140, 140, 140);
  private static final Color CARD_BORDER = new Color(190, 205, 198);

  public Dashboard(String title, String nameUser) {
    super(title, nameUser);

    dashboardPanel = new JPanel();
    dashboardPanel.setBounds(200, 60, 785, 500);
    dashboardPanel.setLayout(null);
    dashboardPanel.setBackground(BG_CREAM);

    // Balance Panel
    balancePanel = new JPanel();
    balancePanel.setBounds(0, 0, 785, 130);
    balancePanel.setLayout(null);
    balancePanel.setBackground(BG_CREAM);

    balanceLabel = new JLabel("Balance : Rs 000000.00", SwingConstants.CENTER);
    balanceLabel.setFont(new Font("Arial", Font.PLAIN, 30));
    balanceLabel.setBounds(0, 15, 785, 45);
    balancePanel.add(balanceLabel);

    forLabel = new JLabel("for :");
    forLabel.setFont(new Font("Arial", Font.PLAIN, 18));
    forLabel.setBounds(255, 75, 45, 32);
    balancePanel.add(forLabel);

    String[] months = {
        "Jan", "Feb", "Mar", "Apr", "May", "Jun",
        "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"
    };
    monthComboBox = new JComboBox<>(months);
    monthComboBox.setFont(new Font("Arial", Font.PLAIN, 14));
    monthComboBox.setBackground(Color.WHITE);
    monthComboBox.setBounds(310, 75, 105, 32);
    balancePanel.add(monthComboBox);

    String[] years = {"2024", "2025", "2026", "2027", "2028"};
    yearComboBox = new JComboBox<>(years);
    yearComboBox.setSelectedItem("2026");
    yearComboBox.setFont(new Font("Arial", Font.PLAIN, 14));
    yearComboBox.setBackground(Color.WHITE);
    yearComboBox.setBounds(430, 75, 105, 32);
    balancePanel.add(yearComboBox);

    // Expense Panel
    expensePanel = new JPanel();
    expensePanel.setBounds(20, 135, 365, 345);
    expensePanel.setLayout(null);
    expensePanel.setBackground(PANEL_PINK);
    expensePanel.setBorder(BorderFactory.createLineBorder(PANEL_BORDER, 1));

    expenseTotalLabel = new JLabel("Expense: Rs 000000.00", SwingConstants.CENTER);
    expenseTotalLabel.setFont(new Font("Arial", Font.PLAIN, 20));
    expenseTotalLabel.setBounds(0, 15, 365, 30);
    expensePanel.add(expenseTotalLabel);

    foodLabel = createCategoryLabel("Food", "Rs 000000.00", 15, 65);
    rentLabel = createCategoryLabel("Rent", "Rs 000000.00", 190, 65);
    healthLabel = createCategoryLabel("Health", "Rs 000000.00", 15, 150);
    transportLabel = createCategoryLabel("Transport", "Rs 000000.00", 190, 150);
    lentLabel = createCategoryLabel("Lent", "Rs 000000.00", 15, 235);
    expenseOthersLabel = createCategoryLabel("Others", "Rs 000000.00", 190, 235);

    expensePanel.add(foodLabel);
    expensePanel.add(rentLabel);
    expensePanel.add(healthLabel);
    expensePanel.add(transportLabel);
    expensePanel.add(lentLabel);
    expensePanel.add(expenseOthersLabel);

    // Income Panel (same dimensions as Expense Panel)
    incomePanel = new JPanel();
    incomePanel.setBounds(400, 135, 365, 345);
    incomePanel.setLayout(null);
    incomePanel.setBackground(PANEL_PINK);
    incomePanel.setBorder(BorderFactory.createLineBorder(PANEL_BORDER, 1));

    incomeTotalLabel = new JLabel("Income: Rs 000000.00", SwingConstants.CENTER);
    incomeTotalLabel.setFont(new Font("Arial", Font.PLAIN, 20));
    incomeTotalLabel.setBounds(0, 15, 365, 30);
    incomePanel.add(incomeTotalLabel);

    salaryLabel = createCategoryLabel("Salary", "Rs 000000.00", 15, 65);
    partTimeLabel = createCategoryLabel("Part-time", "Rs 000000.00", 190, 65);
    borrowedLabel = createCategoryLabel("Borrowed", "Rs 000000.00", 15, 150);
    incomeOthersLabel = createCategoryLabel("Others", "Rs 000000.00", 190, 150);

    incomePanel.add(salaryLabel);
    incomePanel.add(partTimeLabel);
    incomePanel.add(borrowedLabel);
    incomePanel.add(incomeOthersLabel);

    dashboardPanel.add(balancePanel);
    dashboardPanel.add(expensePanel);
    dashboardPanel.add(incomePanel);

    this.add(dashboardPanel);
    revalidate();
    repaint();
  }

  private JLabel createCategoryLabel(String category, String amount, int x, int y) {
    JLabel label = new JLabel(
        "<html><b>" + category + ":</b> " + amount + "</html>",
        SwingConstants.CENTER
    );
    label.setFont(new Font("Arial", Font.PLAIN, 13));
    label.setOpaque(true);
    label.setBackground(CARD_MINT);
    label.setBorder(BorderFactory.createLineBorder(CARD_BORDER, 1));
    label.setBounds(x, y, 160, 52);
    return label;
  }

  
}