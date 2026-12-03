package main;

import model.Transaction;
import model.TransactionRepository;
import model.TransactionStore;
import model.UserDetails;
import model.UserStore;

public class SampleData {
    UserStore userStore = new UserStore();

    public SampleData() {

        UserDetails user1 = new UserDetails("user1", "1990-01-01", 1234567890L, "123", new TransactionStore());
        TransactionRepository user1TxnStore = user1.getTxnStore();
        user1TxnStore.addTxn(new Transaction(1, "EXPENSE", 1000, 1, 2026, "Groceries", "Food"));
        user1TxnStore.addTxn(new Transaction(2, "EXPENSE", 15000, 1, 2026, "January apartment rent", "Rent"));
        user1TxnStore.addTxn(new Transaction(3, "INCOME", 2000, 10, 2025, "Borrowed from friend", "Borrowed"));
        user1TxnStore.addTxn(new Transaction(4, "INCOME", 100000, 8, 2026, "Monthly salary", "Salary"));
        user1TxnStore.addTxn(new Transaction(5, "EXPENSE", 1000, 1, 2026, "Metro and cab fares", "Transport"));
        user1TxnStore.addTxn(new Transaction(6, "EXPENSE", 2400, 1, 2026, "Pharmacy and checkup", "Health"));
        user1TxnStore.addTxn(new Transaction(7, "EXPENSE", 3000, 2, 2026, "Lent to colleague", "Lent"));
        user1TxnStore.addTxn(new Transaction(8, "INCOME", 12000, 2, 2026, "Weekend freelance work", "Part-time"));
        user1TxnStore.addTxn(new Transaction(9, "EXPENSE", 1800, 3, 2026, "Mobile and Wi-Fi bill", "Others"));
        user1TxnStore.addTxn(new Transaction(10, "INCOME", 5000, 3, 2026, "Tax refund", "Others"));


        UserDetails user2 = new UserDetails("user2", "1995-05-15", 9876543210L, "password2", new TransactionStore());
        TransactionRepository user2TxnStore = user2.getTxnStore();
        user2TxnStore.addTxn(new Transaction(101, "INCOME", 65000, 1, 2026, "Monthly salary credit", "Salary"));
        user2TxnStore.addTxn(new Transaction(102, "EXPENSE", 18000, 1, 2026, "Flat rent", "Rent"));
        user2TxnStore.addTxn(new Transaction(103, "EXPENSE", 4200, 1, 2026, "Supermarket & dining", "Food"));
        user2TxnStore.addTxn(new Transaction(104, "EXPENSE", 1500, 2, 2026, "Fuel & bus pass", "Transport"));
        user2TxnStore.addTxn(new Transaction(105, "INCOME", 8500, 2, 2026, "Tutoring sessions", "Part-time"));
        user2TxnStore.addTxn(new Transaction(106, "EXPENSE", 3200, 2, 2026, "Dental visit", "Health"));
        user2TxnStore.addTxn(new Transaction(107, "EXPENSE", 2500, 3, 2026, "Lent to sister", "Lent"));
        user2TxnStore.addTxn(new Transaction(108, "INCOME", 4000, 11, 2025, "Borrowed for travel", "Borrowed"));

        UserDetails user3 = new UserDetails("user3", "1992-03-10", 5555555555L, "password3", new TransactionStore());
        TransactionRepository user3TxnStore = user3.getTxnStore();
        user3TxnStore.addTxn(new Transaction(201, "INCOME", 48000, 1, 2026, "Salary deposit", "Salary"));
        user3TxnStore.addTxn(new Transaction(202, "EXPENSE", 9500, 1, 2026, "Shared room rent", "Rent"));
        user3TxnStore.addTxn(new Transaction(203, "EXPENSE", 3100, 1, 2026, "Mess & groceries", "Food"));
        user3TxnStore.addTxn(new Transaction(204, "EXPENSE", 950, 1, 2026, "Daily commute", "Transport"));
        user3TxnStore.addTxn(new Transaction(205, "EXPENSE", 1200, 2, 2026, "Books & stationery", "Others"));
        user3TxnStore.addTxn(new Transaction(206, "INCOME", 6000, 2, 2026, "Design gig", "Part-time"));
        user3TxnStore.addTxn(new Transaction(207, "INCOME", 2500, 1, 2027, "Year-end bonus", "Others"));
        user3TxnStore.addTxn(new Transaction(208, "EXPENSE", 1800, 1, 2027, "Gym & health check", "Health"));

        userStore.addUser(user1);
        userStore.addUser(user2);
        userStore.addUser(user3);
    }

    public UserStore getUserStore() {
        return userStore;
    }
}
