package view;

import javax.swing.*;
import java.awt.*;
import model.AppValues;

public class TransactionFormView extends JPanel {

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

  public TransactionFormView(String pageTitle, String nameUser, String confirmButtonText) {
    setLayout(null);
    setBackground(ThemeColors.CREAM_BACKGROUND);
    setPreferredSize(new Dimension(785, 500));

    // Page Title
    titleLabel = new JLabel(pageTitle, SwingConstants.CENTER);
    titleLabel.setFont(new Font("Arial", Font.BOLD, 26));
    titleLabel.setBounds(0, 15, 785, 38);
    this.add(titleLabel);

    // Light Pink Form Card
    formPanel = new JPanel();
    formPanel.setBounds(65, 70, 655, 330);
    formPanel.setLayout(null);
    formPanel.setBackground(ThemeColors.LIGHT_PINK);
    formPanel.setBorder(BorderFactory.createLineBorder(ThemeColors.GRAY, 1));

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

    txnTypeComboBox = new JComboBox<>(AppValues.TRANSACTION_TYPES);
    txnTypeComboBox.setFont(fieldFont);
    txnTypeComboBox.setBackground(ThemeColors.BACKGROUND);
    txnTypeComboBox.setBounds(120, 75, 175, 32);
    formPanel.add(txnTypeComboBox);

    categoryLabel = new JLabel("category:");
    categoryLabel.setFont(labelFont);
    categoryLabel.setBounds(340, 75, 85, 30);
    formPanel.add(categoryLabel);

    categoryComboBox = new JComboBox<>(AppValues.FORM_EXPENSE_CATEGORIES);
    categoryComboBox.setFont(fieldFont);
    categoryComboBox.setBackground(ThemeColors.BACKGROUND);
    categoryComboBox.setBounds(430, 75, 190, 32);
    formPanel.add(categoryComboBox);

    // Row 3: month and year
    monthLabel = new JLabel("month:");
    monthLabel.setFont(labelFont);
    monthLabel.setBounds(30, 125, 85, 30);
    formPanel.add(monthLabel);

    monthComboBox = new JComboBox<>(AppValues.MONTHS);
    monthComboBox.setFont(fieldFont);
    monthComboBox.setBackground(ThemeColors.BACKGROUND);
    monthComboBox.setBounds(120, 125, 175, 32);
    formPanel.add(monthComboBox);

    yearLabel = new JLabel("year:");
    yearLabel.setFont(labelFont);
    yearLabel.setBounds(340, 125, 85, 30);
    formPanel.add(yearLabel);

    yearComboBox = new JComboBox<>(AppValues.FORM_YEARS);
    yearComboBox.setSelectedItem("2026");
    yearComboBox.setFont(fieldFont);
    yearComboBox.setBackground(ThemeColors.BACKGROUND);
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
    detailsScrollPane.setBorder(BorderFactory.createLineBorder(ThemeColors.LIGHT_GRAY, 1));
    formPanel.add(detailsScrollPane);

    this.add(formPanel);

    // Confirmation Button
    confirmButton = new JButton(confirmButtonText);
    confirmButton.setFont(new Font("Arial", Font.BOLD, 15));
    confirmButton.setBackground(ThemeColors.ACCENT1);
    confirmButton.setForeground(ThemeColors.TEXT_ON_ACCENT);
    confirmButton.setFocusPainted(false);
    confirmButton.setBounds(295, 422, 195, 42);
    this.add(confirmButton);
  }

  public void updateCategoryOptions(String txnType) {
    String[] categories = "INCOME".equalsIgnoreCase(txnType)
        ? AppValues.FORM_INCOME_CATEGORIES
        : AppValues.FORM_EXPENSE_CATEGORIES;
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