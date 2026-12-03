package model;

import java.util.Map;
import java.util.Set;

public interface TransactionRepository {
    void addTxn(Transaction txn);
    void removeTxn(int txnId);
    Transaction getTxn(int txnId);
    Set<Integer> getTxn_id_array();
    Set<Map.Entry<Integer, Transaction>> get_txn_array();
    Boolean search_txn(int txnId);
}
