package controller;

import model.TransactionRepository;
import model.TransactionStore;
import view.DashboardView;
import model.TxnModel;

public class DashboardController {
    DashboardView dView;
    TransactionRepository txnStore;
    String userName;

    public DashboardController(DashboardView view, TransactionRepository txnStore, String userName){
        this.dView = view;
        this.txnStore = (txnStore==null)? new TransactionStore():txnStore;
        this.userName = userName;

        displayBalance();
        displayExpenseTotal();
        displayIncomeTotal();
        displayExpenseByCategory("Food");   
        displayExpenseByCategory("Rent");
        displayExpenseByCategory("Health");
        displayExpenseByCategory("Transport");
        displayExpenseByCategory("Lent");
        displayExpenseByCategory("Others");
        displayIncomeByCategory("Salary");
        displayIncomeByCategory("Part-time");
        displayIncomeByCategory("Borrowed");
        displayIncomeByCategory("Others");

    }
    void displayBalance(){
        double balance = TxnModel.getBalance(txnStore);
        dView.setBalanceAmount(balance);
    }
    void displayExpenseTotal(){
        double expenseTotal = TxnModel.totalAmountByTxnType(txnStore, "EXPENSE");
        dView.setExpenseTotalAmount(expenseTotal);
    }
    void displayIncomeTotal(){
        double incomeTotal = TxnModel.totalAmountByTxnType(txnStore, "INCOME");
        dView.setIncomeTotalAmount(incomeTotal);
    }
    void displayExpenseByCategory(String category){
        double amount = TxnModel.totalAmountByTxnCat(txnStore, "EXPENSE",category);
        switch(category){
            case "Food":
                dView.setFoodAmount(amount);
                break;
            case "Rent":
                dView.setRentAmount(amount);
                break;
            case "Health":
                dView.setHealthAmount(amount);
                break;
            case "Transport":
                dView.setTransportAmount(amount);
                break;
            case "Lent":
                dView.setLentAmount(amount);
                break;
            case "Others":
                dView.setExpenseOthersAmount(amount);
                break;
        }
    }

    void displayIncomeByCategory(String category){
        double amount = TxnModel.totalAmountByTxnCat(txnStore, "INCOME", category);
        switch(category){
            case "Salary":
                dView.setSalaryAmount(amount);
                break;
            case "Part-time":
                dView.setPartTimeAmount(amount);
                break;
            case "Borrowed":
                dView.setBorrowedAmount(amount);
                break;
            case "Others":
                dView.setIncomeOthersAmount(amount);
                break;
        }
    }

    public void reloadDashboard(){
        displayBalance();
        displayExpenseTotal();
        displayIncomeTotal();
        displayExpenseByCategory("Food");   
        displayExpenseByCategory("Rent");
        displayExpenseByCategory("Health");
        displayExpenseByCategory("Transport");
        displayExpenseByCategory("Lent");
        displayExpenseByCategory("Others");
        displayIncomeByCategory("Salary");
        displayIncomeByCategory("Part-time");
        displayIncomeByCategory("Borrowed");
        displayIncomeByCategory("Others");
    }

    

}
