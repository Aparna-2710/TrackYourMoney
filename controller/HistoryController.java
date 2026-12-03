package controller;

import model.Transaction;
import model.TransactionRepository;
import model.TransactionStore;
import model.AppValues;
import view.HistoryView;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class HistoryController {

  private final HistoryView view;
  private TransactionRepository store;
  private final String userName;

  public HistoryController(HistoryView view, TransactionRepository store, String userName) {
    this.view = view;
    this.store = (store != null) ? store : new TransactionStore();
    this.userName = userName;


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
      String monthText = (m >= 1 && m <= 12)
          ? AppValues.MONTH_NAMES[m]
          : String.valueOf(m);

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
