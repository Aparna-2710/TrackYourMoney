package view;

import javax.swing.SwingUtilities;

import controller.HistoryController;
import model.TransactionStore;

public class TestView {
    public static void main(String[] args) {  
      /*SwingUtilities.invokeLater(() -> {
        new Dashboard("Dashboard", "Aparna");
      });*/

      SwingUtilities.invokeLater(() -> {
        TransactionStore store = new TransactionStore();
        HistoryView historyView = new HistoryView("Transaction History", "Niharika");
        new HistoryController(historyView, store);
      });
  }
    
    
}
