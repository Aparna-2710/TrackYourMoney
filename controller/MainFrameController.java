package controller;

import model.TransactionRepository;
import model.TransactionStore;
import view.AuthFrame;
import view.DashboardView;
import view.HistoryView;
import view.MainFrame;
import view.ThankyouPageView;
import view.TransactionFormView;

import javax.swing.*;
import java.awt.event.ActionListener;

public class MainFrameController {

  private final TransactionRepository txnStore;
  private final MainFrame mainFrame;
  private final String userName;

  private final DashboardView dashboardView;
  private final HistoryView historyView;
  private final TransactionFormView addTransactionView;
  private final TransactionFormView modifyTransactionView;

  private final DashboardController dashboardController;
  private final HistoryController historyController;
  private final AddTransactionController addController;
  private final ModifyTransactionController modifyController;

  public MainFrameController(TransactionRepository txnStore, MainFrame mainFrame, String userName) {
    this.txnStore = (txnStore == null) ? new TransactionStore() : txnStore;
    this.mainFrame = mainFrame;
    this.userName = userName;

    // Create each page panel once
    dashboardView = new DashboardView("TRACK YOUR MONEY: Dashboard", userName);
    historyView = new HistoryView("TRACK YOUR MONEY: History", userName);
    addTransactionView = new TransactionFormView("Add Transaction", userName, "Add Transaction");
    modifyTransactionView = new TransactionFormView("Modify Transaction", userName, "Modify Transaction");

    // Wire each page's controller once
    dashboardController = new DashboardController(dashboardView, this.txnStore, userName);
    historyController = new HistoryController(historyView, this.txnStore, userName);
    addController = new AddTransactionController(addTransactionView, this.txnStore, userName);
    modifyController = new ModifyTransactionController(modifyTransactionView, this.txnStore, userName);

    // Register all panels into MainFrame's CardLayout
    mainFrame.contentPanel.add(dashboardView, "DASHBOARD");
    mainFrame.contentPanel.add(historyView, "HISTORY");
    mainFrame.contentPanel.add(addTransactionView, "ADD");
    mainFrame.contentPanel.add(modifyTransactionView, "MODIFY");

    // Show Dashboard initially
    mainFrame.setTitle("TRACK YOUR MONEY: Dashboard");
    mainFrame.cardLayout.show(mainFrame.contentPanel, "DASHBOARD");

    addMainNavigationToLeftPanel();
  }

  private void addMainNavigationToLeftPanel() {
    ActionListener navListener = e -> {
      Object src = e.getSource();

      if (src == mainFrame.dashboardButton) {
        mainFrame.setTitle("TRACK YOUR MONEY: Dashboard");
        dashboardController.reloadDashboard();
        mainFrame.cardLayout.show(mainFrame.contentPanel, "DASHBOARD");

      } else if (src == mainFrame.historyButton) {
            mainFrame.setTitle("TRACK YOUR MONEY: History");
            historyController.loadTransactions();
            mainFrame.cardLayout.show(mainFrame.contentPanel, "HISTORY");

      } else if (src == mainFrame.addTransactionButton) {
            mainFrame.setTitle("TRACK YOUR MONEY: Add Transaction");
            mainFrame.cardLayout.show(mainFrame.contentPanel, "ADD");

      } else if (src == mainFrame.modifyButton) {
            mainFrame.setTitle("TRACK YOUR MONEY: Modify Transaction");
            mainFrame.cardLayout.show(mainFrame.contentPanel, "MODIFY");

      } else if (src == mainFrame.logoutButton) {
            mainFrame.dispose();
            AuthFrame authFrame = new AuthFrame("TRACK YOUR MONEY: Thank You");
            new AuthFrameController(authFrame, null); 
            authFrame.cardLayout.show(authFrame.container, "THANKYOU");
      }
    };

    mainFrame.dashboardButton.addActionListener(navListener);
    mainFrame.historyButton.addActionListener(navListener);
    mainFrame.addTransactionButton.addActionListener(navListener);
    mainFrame.modifyButton.addActionListener(navListener);
    mainFrame.logoutButton.addActionListener(navListener);
  }
}