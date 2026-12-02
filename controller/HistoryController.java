package controller;

import model.Transaction;
import model.TransactionStore;
import view.HistoryView;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class HistoryController {

  private final HistoryView view;
  private TransactionStore store;
  private final String userName;

  private static final String[] MONTH_NAMES = {
      "", "Jan", "Feb", "Mar", "Apr", "May", "Jun",
      "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"
  };

  public HistoryController(HistoryView view, TransactionStore store, String userName) {
    this.view = view;
    this.store = (store != null) ? store : new TransactionStore();
    this.userName = userName;

    //Sample data; DELETE LATER
    store.addTxn(new Transaction(101, "EXPENSE", 450.00, 1, 2026, "Lunch with client", "Food"));
store.addTxn(new Transaction(102, "EXPENSE", 12000.00, 1, 2026, "January apartment rent", "Rent"));
store.addTxn(new Transaction(103, "INCOME", 55000.00, 1, 2026, "Monthly salary credit", "Salary"));
store.addTxn(new Transaction(104, "EXPENSE", 180.50, 2, 2026, "Metro and bus pass", "Transport"));
store.addTxn(new Transaction(105, "EXPENSE", 850.00, 2, 2026, "Pharmacy medicines", "Health"));
store.addTxn(new Transaction(106, "INCOME", 8500.00, 3, 2026, "Weekend freelance UI task", "Part-time"));
store.addTxn(new Transaction(107, "EXPENSE", 2000.00, 3, 2026, "Lent to Rahul", "Lent"));
store.addTxn(new Transaction(108, "INCOME", 5000.00, 1, 2027, "Borrowed from friend", "Borrowed"));
store.addTxn(new Transaction(109, "EXPENSE", 640.00, 1, 2027, "Stationery and supplies", "Others"));

    initListeners();
    loadTransactions();
  }

  private void initListeners() {
    view.getMonthComboBox().addActionListener(e -> applyFilters());
    view.getYearComboBox().addActionListener(e -> applyFilters());
    view.getExpenseCheckBox().addActionListener(e -> applyFilters());
    view.getIncomeCheckBox().addActionListener(e -> applyFilters());
  }

  public void loadTransactions() {
    DefaultTableModel model = view.getTableModel();
    model.setRowCount(0);

    for (Map.Entry<Integer, Transaction> entry : store.get_txn_array()) {
      Transaction t = entry.getValue();
      int m = t.getMonth();
      String monthText = (m >= 1 && m <= 12) ? MONTH_NAMES[m] : String.valueOf(m);

      model.addRow(new Object[]{
          t.getId(),
          String.format("Rs %.2f", t.getAmount()),
          t.getType(),
          t.getCat(),
          monthText,
          t.getYear(),
          t.getDetails()
      });
    }
    applyFilters();
  }

  public void applyFilters() {
    String selectedMonth = (String) view.getMonthComboBox().getSelectedItem();
    String selectedYear = (String) view.getYearComboBox().getSelectedItem();
    boolean showExpense = view.getExpenseCheckBox().isSelected();
    boolean showIncome = view.getIncomeCheckBox().isSelected();

    List<RowFilter<Object, Object>> filters = new ArrayList<>();

    if (selectedMonth != null && !selectedMonth.equals("All")) {
      filters.add(RowFilter.regexFilter("^" + selectedMonth + "$", 4));
    }

    if (selectedYear != null && !selectedYear.equals("All")) {
      filters.add(RowFilter.regexFilter("^" + selectedYear + "$", 5));
    }

    filters.add(new RowFilter<Object, Object>() {
      @Override
      public boolean include(Entry<? extends Object, ? extends Object> entry) {
        String type = entry.getStringValue(2);
        if (showExpense && type.equalsIgnoreCase("EXPENSE")) {
          return true;
        }
        if (showIncome && type.equalsIgnoreCase("INCOME")) {
          return true;
        }
        return false;
      }
    });

    view.getRowSorter().setRowFilter(RowFilter.andFilter(filters));
  }

}
