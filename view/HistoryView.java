package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import model.AppValues;

public class HistoryView extends JPanel {

  private JLabel titleLabel;
  private JLabel filterByLabel;
  private JComboBox<String> monthComboBox;
  private JComboBox<String> yearComboBox;
  private JCheckBox expenseCheckBox;
  private JCheckBox incomeCheckBox;

  private JTable historyTable;
  private DefaultTableModel tableModel;
  private TableRowSorter<DefaultTableModel> rowSorter;
  private JScrollPane scrollPane;

  public HistoryView(String title, String nameUser) {

    setLayout(null);
    setBackground(ThemeColors.CREAM_BACKGROUND);
    setPreferredSize(new Dimension(785, 500));

    // Title
    titleLabel = new JLabel("Transaction History", SwingConstants.CENTER);
    titleLabel.setFont(new Font("Arial", Font.BOLD, 26));
    titleLabel.setBounds(0, 15, 785, 38);
    this.add(titleLabel);

    // Filter Controls
    filterByLabel = new JLabel("Filter by:");
    filterByLabel.setFont(new Font("Arial", Font.PLAIN, 16));
    filterByLabel.setBounds(20, 70, 70, 30);
    this.add(filterByLabel);

    monthComboBox = new JComboBox<>(AppValues.HISTORY_MONTHS);
    monthComboBox.setFont(new Font("Arial", Font.PLAIN, 14));
    monthComboBox.setBackground(ThemeColors.BACKGROUND);
    monthComboBox.setBounds(95, 70, 100, 30);
    this.add(monthComboBox);

    yearComboBox = new JComboBox<>(AppValues.HISTORY_YEARS);
    yearComboBox.setFont(new Font("Arial", Font.PLAIN, 14));
    yearComboBox.setBackground(ThemeColors.BACKGROUND);
    yearComboBox.setBounds(210, 70, 100, 30);
    this.add(yearComboBox);

    expenseCheckBox = new JCheckBox("Expense", true);
    expenseCheckBox.setFont(new Font("Arial", Font.PLAIN, 15));
    expenseCheckBox.setBackground(ThemeColors.CREAM_BACKGROUND);
    expenseCheckBox.setFocusPainted(false);
    expenseCheckBox.setBounds(335, 70, 95, 30);
    this.add(expenseCheckBox);

    incomeCheckBox = new JCheckBox("Income", true);
    incomeCheckBox.setFont(new Font("Arial", Font.PLAIN, 15));
    incomeCheckBox.setBackground(ThemeColors.CREAM_BACKGROUND);
    incomeCheckBox.setFocusPainted(false);
    incomeCheckBox.setBounds(440, 70, 95, 30);
    this.add(incomeCheckBox);

    // Read-only, scrollable, filterable table
    tableModel = new DefaultTableModel(AppValues.HISTORY_COLUMNS, 0) {
      @Override
      public boolean isCellEditable(int row, int column) {
        return false;
      }
    };

    historyTable = new JTable(tableModel);
    historyTable.setFont(new Font("Arial", Font.PLAIN, 12));
    historyTable.setRowHeight(24);
    historyTable.setFillsViewportHeight(true);
    historyTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    historyTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
    historyTable.getTableHeader().setBackground(ThemeColors.LIGHT_GREEN);
    historyTable.getTableHeader().setReorderingAllowed(false);

    for (int i = 0; i < AppValues.HISTORY_COLUMN_WIDTHS.length; i++) {
      historyTable.getColumnModel().getColumn(i)
          .setPreferredWidth(AppValues.HISTORY_COLUMN_WIDTHS[i]);
    }

    rowSorter = new TableRowSorter<>(tableModel);
    historyTable.setRowSorter(rowSorter);

    scrollPane = new JScrollPane(historyTable);
    scrollPane.setBounds(20, 120, 745, 360);
    scrollPane.setBorder(BorderFactory.createLineBorder(ThemeColors.LIGHT_GREEN2, 1));
    scrollPane.getViewport().setBackground(ThemeColors.BACKGROUND);
    this.add(scrollPane);

    revalidate();
    repaint();
  }

  public JComboBox<String> getMonthComboBox() {
    return monthComboBox;
  }

  public JComboBox<String> getYearComboBox() {
    return yearComboBox;
  }

  public JCheckBox getExpenseCheckBox() {
    return expenseCheckBox;
  }

  public JCheckBox getIncomeCheckBox() {
    return incomeCheckBox;
  }

  public DefaultTableModel getTableModel() {
    return tableModel;
  }

  public TableRowSorter<DefaultTableModel> getRowSorter() {
    return rowSorter;
  }
}