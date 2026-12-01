package view;

import javax.swing.SwingUtilities;

import controller.AddTransactionController;
import controller.HistoryController;
import controller.RegisterPageController;
//import controller.ModifyTransactionController;
import model.TransactionStore;

public class TestView {
    public static void main(String[] args) {  
      /*SwingUtilities.invokeLater(() -> {
        new Dashboard("Dashboard", "Aparna");
      });*/

      /*SwingUtilities.invokeLater(() -> {
        TransactionStore store = new TransactionStore();
        HistoryView historyView = new HistoryView("Transaction History", "Niharika");
        new HistoryController(historyView, store);
      }); */

      /*SwingUtilities.invokeLater(() -> {
      TransactionStore store = new TransactionStore();
      TransactionFormView addView = new TransactionFormView("Add Transaction", "Add Transaction", "Aparna");
      new AddTransactionController(addView, store);
      });  */

      /*SwingUtilities.invokeLater(() -> {
      TransactionStore store = new TransactionStore();
      TransactionFormView modifyView = new TransactionFormView("Modify Transaction", "Modify Transaction", "Aparna");
      new ModifyTransactionController(modifyView, store);
      });*/

      /*SwingUtilities.invokeLater(() -> {
        new LoginPageView("Login");
      });*/

      SwingUtilities.invokeLater(() -> {
        RegisterPageView rpView = new RegisterPageView("Register");
        new RegisterPageController(rpView, null);
      });


  }
    
    
}
