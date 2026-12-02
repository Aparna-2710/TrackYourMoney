package view;

import javax.swing.*;
import java.awt.*;

public class TransactionFormView extends MainFrame {

  private JPanel formContainerPanel;
  private JPanel formPanel;

  private JLabel titleLabel;
  private JLabel txnIdLabel;
  private JLabel amountLabel;
  private JLabel txnTypeLabel;
  private JLabel categoryLabel;
  private JLabel monthLabel;
  private JLabel yearLabel;
  private JLabel detailsLabel;

  private JTextField txnIdField;
  private JTextField amountField;
  private JComboBox<String> txnTypeComboBox;
  private JComboBox<String> categoryComboBox;
  private JComboBox<String> monthComboBox;
  private JComboBox<String> yearComboBox;
  private JTextArea detailsArea;
  private JScrollPane detailsScrollPane;

  private JButton confirmButton;

  private static final Color BG_CREAM = new Color(255, 253, 249);
  private static final Color PANEL_PINK = new Color(254, 232, 237); // #FEE8ED
  private static final Color BUTTON_GREEN = new Color(22, 163, 74); // #16A34A
  private static final Color PANEL_BORDER = new Color(140, 140, 140);
  private static final Color FIELD_BORDER = new Color(180, 180, 180);

  public static final String[] EXPENSE_CATEGORIES = {
      "Food", "Rent", "Health", "Transport", "Lent", "Others"
  };

  public static final String[] INCOME_CATEGORIES = {
      "Salary", "Part-time", "Borrowed", "Others"
  };

  public TransactionFormView(String pageTitle,  String nameUser, String confirmButtonText) {
    super(pageTitle, nameUser);

    formContainerPanel = new JPanel();
    formContainerPanel.setBounds(200, 60, 785, 500);
    formContainerPanel.setLayout(null);
    formContainerPanel.setBackground(BG_CREAM);

    // Page Title
    titleLabel = new JLabel(pageTitle, SwingConstants.CENTER);
    titleLabel.setFont(new Font("Arial", Font.BOLD, 26));
    titleLabel.setBounds(0, 15, 785, 38);
    formContainerPanel.add(titleLabel);

    // Light Pink Form Card
    formPanel = new JPanel();
    formPanel.setBounds(65, 70, 655, 330);
    formPanel.setLayout(null);
    formPanel.setBackground(PANEL_PINK);
    formPanel.setBorder(BorderFactory.createLineBorder(PANEL_BORDER, 1));

    Font labelFont = new Font("Arial", Font.PLAIN, 15);
    Font fieldFont = new Font("Arial", Font.PLAIN, 14);

    // Row 1: txn_id and amount
    txnIdLabel = new JLabel("txn_id:");
    txnIdLabel.setFont(labelFont);
    txnIdLabel.setBounds(30, 25, 85, 30);
    formPanel.add(txnIdLabel);

    txnIdField = new JTextField();
    txnIdField.setFont(fieldFont);
    txnIdField.setBounds(120, 25, 175, 32);
    formPanel.add(txnIdField);

    amountLabel = new JLabel("amount:");
    amountLabel.setFont(labelFont);
    amountLabel.setBounds(340, 25, 85, 30);
    formPanel.add(amountLabel);

    amountField = new JTextField();
    amountField.setFont(fieldFont);
    amountField.setBounds(430, 25, 190, 32);
    formPanel.add(amountField);

    // Row 2: txn_type and category
    txnTypeLabel = new JLabel("txn_type:");
    txnTypeLabel.setFont(labelFont);
    txnTypeLabel.setBounds(30, 75, 85, 30);
    formPanel.add(txnTypeLabel);

    txnTypeComboBox = new JComboBox<>(new String[]{"EXPENSE", "INCOME"});
    txnTypeComboBox.setFont(fieldFont);
    txnTypeComboBox.setBackground(Color.WHITE);
    txnTypeComboBox.setBounds(120, 75, 175, 32);
    formPanel.add(txnTypeComboBox);

    categoryLabel = new JLabel("category:");
    categoryLabel.setFont(labelFont);
    categoryLabel.setBounds(340, 75, 85, 30);
    formPanel.add(categoryLabel);

    categoryComboBox = new JComboBox<>(EXPENSE_CATEGORIES);
    categoryComboBox.setFont(fieldFont);
    categoryComboBox.setBackground(Color.WHITE);
    categoryComboBox.setBounds(430, 75, 190, 32);
    formPanel.add(categoryComboBox);

    // Row 3: month and year
    monthLabel = new JLabel("month:");
    monthLabel.setFont(labelFont);
    monthLabel.setBounds(30, 125, 85, 30);
    formPanel.add(monthLabel);

    String[] months = {
        "Jan", "Feb", "Mar", "Apr", "May", "Jun",
        "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"
    };
    monthComboBox = new JComboBox<>(months);
    monthComboBox.setFont(fieldFont);
    monthComboBox.setBackground(Color.WHITE);
    monthComboBox.setBounds(120, 125, 175, 32);
    formPanel.add(monthComboBox);

    yearLabel = new JLabel("year:");
    yearLabel.setFont(labelFont);
    yearLabel.setBounds(340, 125, 85, 30);
    formPanel.add(yearLabel);

    String[] years = {"2024", "2025", "2026", "2027", "2028"};
    yearComboBox = new JComboBox<>(years);
    yearComboBox.setSelectedItem("2026");
    yearComboBox.setFont(fieldFont);
    yearComboBox.setBackground(Color.WHITE);
    yearComboBox.setBounds(430, 125, 190, 32);
    formPanel.add(yearComboBox);

    // Row 4: details
    detailsLabel = new JLabel("details:");
    detailsLabel.setFont(labelFont);
    detailsLabel.setBounds(30, 175, 85, 30);
    formPanel.add(detailsLabel);

    detailsArea = new JTextArea();
    detailsArea.setFont(fieldFont);
    detailsArea.setLineWrap(true);
    detailsArea.setWrapStyleWord(true);

    detailsScrollPane = new JScrollPane(detailsArea);
    detailsScrollPane.setBounds(120, 175, 500, 125);
    detailsScrollPane.setBorder(BorderFactory.createLineBorder(FIELD_BORDER, 1));
    formPanel.add(detailsScrollPane);

    formContainerPanel.add(formPanel);

    // Confirmation Button
    confirmButton = new JButton(confirmButtonText);
    confirmButton.setFont(new Font("Arial", Font.BOLD, 15));
    confirmButton.setBackground(BUTTON_GREEN);
    confirmButton.setForeground(Color.WHITE);
    confirmButton.setFocusPainted(false);
    confirmButton.setBounds(295, 422, 195, 42);
    formContainerPanel.add(confirmButton);

    this.add(formContainerPanel);
    revalidate();
    repaint();
  }

  public void updateCategoryOptions(String txnType) {
    String[] categories = "INCOME".equalsIgnoreCase(txnType)
        ? INCOME_CATEGORIES
        : EXPENSE_CATEGORIES;
    categoryComboBox.setModel(new DefaultComboBoxModel<>(categories));
  }

  public JTextField getTxnIdField() {
    return txnIdField;
  }

  public JTextField getAmountField() {
    return amountField;
  }

  public JComboBox<String> getTxnTypeComboBox() {
    return txnTypeComboBox;
  }

  public JComboBox<String> getCategoryComboBox() {
    return categoryComboBox;
  }

  public JComboBox<String> getMonthComboBox() {
    return monthComboBox;
  }

  public JComboBox<String> getYearComboBox() {
    return yearComboBox;
  }

  public JTextArea getDetailsArea() {
    return detailsArea;
  }

  public JButton getConfirmButton() {
    return confirmButton;
  }
}
