package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;

public class HistoryView extends MainFrame {

  private JPanel historyPanel;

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

  private static final Color BG_CREAM = new Color(255, 253, 249);
  private static final Color HEADER_MINT = new Color(230, 239, 234); // #E6EFEA
  private static final Color TABLE_BORDER = new Color(190, 205, 198);

  public HistoryView(String title, String nameUser) {
    super(title, nameUser);

    historyPanel = new JPanel();
    historyPanel.setBounds(200, 60, 785, 500);
    historyPanel.setLayout(null);
    historyPanel.setBackground(BG_CREAM);

    // Title
    titleLabel = new JLabel("Transaction History", SwingConstants.CENTER);
    titleLabel.setFont(new Font("Arial", Font.BOLD, 26));
    titleLabel.setBounds(0, 15, 785, 38);
    historyPanel.add(titleLabel);

    // Filter Controls
    filterByLabel = new JLabel("Filter by:");
    filterByLabel.setFont(new Font("Arial", Font.PLAIN, 16));
    filterByLabel.setBounds(20, 70, 70, 30);
    historyPanel.add(filterByLabel);

    String[] months = {
        "All", "Jan", "Feb", "Mar", "Apr", "May", "Jun",
        "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"
    };
    monthComboBox = new JComboBox<>(months);
    monthComboBox.setFont(new Font("Arial", Font.PLAIN, 14));
    monthComboBox.setBackground(Color.WHITE);
    monthComboBox.setBounds(95, 70, 100, 30);
    historyPanel.add(monthComboBox);

    String[] years = {"All", "2024", "2025", "2026", "2027", "2028"};
    yearComboBox = new JComboBox<>(years);
    yearComboBox.setFont(new Font("Arial", Font.PLAIN, 14));
    yearComboBox.setBackground(Color.WHITE);
    yearComboBox.setBounds(210, 70, 100, 30);
    historyPanel.add(yearComboBox);

    expenseCheckBox = new JCheckBox("Expense", true);
    expenseCheckBox.setFont(new Font("Arial", Font.PLAIN, 15));
    expenseCheckBox.setBackground(BG_CREAM);
    expenseCheckBox.setFocusPainted(false);
    expenseCheckBox.setBounds(335, 70, 95, 30);
    historyPanel.add(expenseCheckBox);

    incomeCheckBox = new JCheckBox("Income", true);
    incomeCheckBox.setFont(new Font("Arial", Font.PLAIN, 15));
    incomeCheckBox.setBackground(BG_CREAM);
    incomeCheckBox.setFocusPainted(false);
    incomeCheckBox.setBounds(440, 70, 95, 30);
    historyPanel.add(incomeCheckBox);

    // Read-only, scrollable, filterable table
    String[] columns = {"txn_id", "amount", "type", "category", "month", "year", "details"};
    tableModel = new DefaultTableModel(columns, 0) {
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
    historyTable.getTableHeader().setBackground(HEADER_MINT);
    historyTable.getTableHeader().setReorderingAllowed(false);

    int[] colWidths = {55, 105, 75, 95, 65, 60, 290};
    for (int i = 0; i < colWidths.length; i++) {
      historyTable.getColumnModel().getColumn(i).setPreferredWidth(colWidths[i]);
    }

    rowSorter = new TableRowSorter<>(tableModel);
    historyTable.setRowSorter(rowSorter);

    scrollPane = new JScrollPane(historyTable);
    scrollPane.setBounds(20, 120, 745, 360);
    scrollPane.setBorder(BorderFactory.createLineBorder(TABLE_BORDER, 1));
    scrollPane.getViewport().setBackground(Color.WHITE);
    historyPanel.add(scrollPane);

    this.add(historyPanel);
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