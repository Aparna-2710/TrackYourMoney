package model;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class TransactionStore implements TransactionRepository {
    private Map<Integer, Transaction> txnMap;

    public TransactionStore() {
        txnMap = new LinkedHashMap<>();
    }

    @Override
    public void addTxn(Transaction txn) {
        txnMap.put(txn.getId(), txn);
    }

    @Override
    public void removeTxn(int txn_id){
        txnMap.remove(txn_id);
    }
    @Override
    public Transaction getTxn(int txn_id){
        return txnMap.get(txn_id);     
    }
    
    @Override
    public Set<Integer> getTxn_id_array(){
        return txnMap.keySet();
    }
    @Override
    public  Set<Map.Entry<Integer,Transaction>> get_txn_array(){
        return txnMap.entrySet();
    }
    @Override
    public Boolean search_txn(int txn_id){
        return txnMap.containsKey(txn_id);
    }

    //Filter method
    List<Transaction> getTxnsByMonth(String month){
        List<Transaction> monthTxn = new ArrayList<>() ;
        //IMPLEMENT

        return monthTxn;   
    }
    List<Transaction> getTxnsByYear(int year){
        List<Transaction> filteredTxn = new ArrayList<>() ;
        //IMPLEMENT

        return filteredTxn;   
    }
    List<Transaction> getTxnsByMonthYear(String month){
        List<Transaction> filteredTxn = new ArrayList<>();
        //IMPLEMENT using filter by month anf year

        return filteredTxn ;   
    }






    


    
}
