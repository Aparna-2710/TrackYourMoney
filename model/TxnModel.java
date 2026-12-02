package model;


public class TxnModel{
    //For HELPER FUNCTIONS

    public static boolean isValidAmount(double amount){
        return amount>=0.0;
    }

    public static double totalAmountByTxnType(TransactionStore txnMap, String txnType){
        double total = 0.0;
        for(int txn_id : txnMap.getTxn_id_array()){
            Transaction txn = txnMap.getTxn(txn_id);
            if(txn.getType().equals(txnType)){
                total += txn.getAmount();
            }
        }
        return total;    
    }

    public static double getBalance(TransactionStore txnMap){
        double totalIncome = TxnModel.totalAmountByTxnType(txnMap, "INCOME");
        double totalExpense = TxnModel.totalAmountByTxnType(txnMap, "EXPENSE");

        return (totalIncome-totalExpense);
    }

    public static double totalAmountByTxnCat(TransactionStore txnMap, String txnCat){
        double total = 0.0;
        for(int txn_id : txnMap.getTxn_id_array()){
            Transaction txn = txnMap.getTxn(txn_id);
            if(txn.getCat().equals(txnCat)){
                total += txn.getAmount();
            }
        }
        return total;
    }



    
   
}