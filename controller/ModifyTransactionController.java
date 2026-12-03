package controller;

import model.Transaction;
import model.TransactionRepository;
import model.TransactionStore;
import view.TransactionFormView;

import javax.swing.*;

public class ModifyTransactionController {

  private final TransactionFormView view;
  private final TransactionRepository store;
  private final String userName;

  public ModifyTransactionController(TransactionFormView view, TransactionRepository store, String userName) {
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

    // Pressing Enter in txn_id loads existing transaction details into the form
    view.getTxnIdField().addActionListener(e -> loadTransactionById());

    view.getConfirmButton().addActionListener(e -> handleModifyTransaction());
  }

  private void loadTransactionById() {
    try {
      int txnId = Integer.parseInt(view.getTxnIdField().getText().trim());
      Transaction existing = store.getTxn(txnId);
      if (existing == null) {
        JOptionPane.showMessageDialog(view, "Transaction ID " + txnId + " not found.", "Not Found", JOptionPane.WARNING_MESSAGE);
        return;
      }

      view.getAmountField().setText(String.valueOf(existing.getAmount()));
      view.getTxnTypeComboBox().setSelectedItem(existing.getType());
      view.updateCategoryOptions(existing.getType());
      view.getCategoryComboBox().setSelectedItem(existing.getCat());

      int monthIdx = existing.getMonth() - 1;
      if (monthIdx >= 0 && monthIdx < 12) {
        view.getMonthComboBox().setSelectedIndex(monthIdx);
      }

      view.getYearComboBox().setSelectedItem(String.valueOf(existing.getYear()));
      view.getDetailsArea().setText(existing.getDetails());
    } catch (NumberFormatException ex) {
      JOptionPane.showMessageDialog(view, "Please enter a valid numeric txn_id.", "Invalid Input", JOptionPane.ERROR_MESSAGE);
    }
  }

  private void handleModifyTransaction() {
    try {
      int txnId = Integer.parseInt(view.getTxnIdField().getText().trim());

      if (!Boolean.TRUE.equals(store.search_txn(txnId))) {
        JOptionPane.showMessageDialog(view, "Transaction ID " + txnId + " does not exist.", "Not Found", JOptionPane.WARNING_MESSAGE);
        return;
      }

      double amount = Double.parseDouble(view.getAmountField().getText().trim());
      if (amount <= 0) {
        JOptionPane.showMessageDialog(view, "Amount must be greater than 0.", "Invalid Input", JOptionPane.WARNING_MESSAGE);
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

      Transaction updated = new Transaction(txnId, type, amount, month, year, details, category);
      store.removeTxn(txnId);
      store.addTxn(updated);

      JOptionPane.showMessageDialog(view, "Transaction " + txnId + " modified successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
    } catch (NumberFormatException ex) {
      JOptionPane.showMessageDialog(view, "Please enter a valid numeric txn_id and amount.", "Invalid Input", JOptionPane.ERROR_MESSAGE);
    }
  }

}
