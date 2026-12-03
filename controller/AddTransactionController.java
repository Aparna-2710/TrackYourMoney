package controller;

import model.Transaction;
import model.TransactionRepository;
import model.TransactionStore;
import view.TransactionFormView;

import javax.swing.*;

public class AddTransactionController {

  private final TransactionFormView view;
  private final TransactionRepository store;
  private final String userName;

  public AddTransactionController(TransactionFormView view, TransactionRepository store, String userName) {
    this.view = view;
    this.store = (store != null) ? store : new TransactionStore();
    this.userName = userName;

    initListeners();
  }

  private void initListeners() {
    view.getTxnTypeComboBox().addActionListener(e -> {
      String selectedType = (String) view.getTxnTypeComboBox().getSelectedItem();
      view.updateCategoryOptions(selectedType);
    });

    view.getConfirmButton().addActionListener(e -> handleAddTransaction());
  }

  private void handleAddTransaction() {
    try {
      int txnId = Integer.parseInt(view.getTxnIdField().getText().trim());
      double amount = Double.parseDouble(view.getAmountField().getText().trim());

      if (amount <= 0) {
        JOptionPane.showMessageDialog(view, "Amount must be greater than 0.", "Invalid Input", JOptionPane.WARNING_MESSAGE);
        return;
      }

      if (Boolean.TRUE.equals(store.search_txn(txnId))) {
        JOptionPane.showMessageDialog(view, "Transaction ID " + txnId + " already exists.", "Duplicate ID", JOptionPane.WARNING_MESSAGE);
        return;
      }

      String type = (String) view.getTxnTypeComboBox().getSelectedItem();
      String category = (String) view.getCategoryComboBox().getSelectedItem();
      int month = view.getMonthComboBox().getSelectedIndex() + 1;
      int year = Integer.parseInt((String) view.getYearComboBox().getSelectedItem());
      String details = view.getDetailsArea().getText().trim();
      if (details.isEmpty()) {
        details = "NA";
      }

      Transaction txn = new Transaction(txnId, type, amount, month, year, details, category);
      store.addTxn(txn);

      JOptionPane.showMessageDialog(view, "Transaction " + txnId + " added successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
      clearForm();
    } catch (NumberFormatException ex) {
      JOptionPane.showMessageDialog(view, "Please enter a valid numeric txn_id and amount.", "Invalid Input", JOptionPane.ERROR_MESSAGE);
    }
  }

  private void clearForm() {
    view.getTxnIdField().setText("");
    view.getAmountField().setText("");
    view.getDetailsArea().setText("");
    view.getTxnTypeComboBox().setSelectedIndex(0);
    view.updateCategoryOptions("EXPENSE");
    view.getMonthComboBox().setSelectedIndex(0);
    view.getYearComboBox().setSelectedItem("2026");
  }

}