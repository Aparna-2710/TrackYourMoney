package model;

public class AppValues {
    public static final String INCOME = "INCOME";
    public static final String EXPENSE = "EXPENSE";

    public static final String[] EXPENSE_CATEGORIES = {
        "FOOD", "RENT", "HEALTH", "TRANSPORT", "LENT", "OTHER EXPENSES"
    };
    public static final String[] INCOME_CATEGORIES = {
        "SALARY", "PART-TIME", "BORROWED", "OTHER INCOMES"
    };
    public static final String[] FORM_EXPENSE_CATEGORIES = {
        "Food", "Rent", "Health", "Transport", "Lent", "Others"
    };
    public static final String[] FORM_INCOME_CATEGORIES = {
        "Salary", "Part-time", "Borrowed", "Others"
    };
    public static final String[] TRANSACTION_TYPES = {EXPENSE, INCOME};

    public static final String[] MONTHS = {
        "Jan", "Feb", "Mar", "Apr", "May", "Jun",
        "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"
    };
    public static final String[] MONTH_NAMES = {
        "", "Jan", "Feb", "Mar", "Apr", "May", "Jun",
        "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"
    };
    public static final String[] HISTORY_MONTHS = {
        "All", "Jan", "Feb", "Mar", "Apr", "May", "Jun",
        "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"
    };

    public static final int[] YEARS = {2026, 2027};
    public static final String[] FORM_YEARS = {"2024", "2025", "2026", "2027", "2028"};
    public static final String[] HISTORY_YEARS = {
        "All", "2024", "2025", "2026", "2027", "2028"
    };

    public static final String[] HISTORY_COLUMNS = {
        "txn_id", "amount", "type", "category", "month", "year", "details"
    };
    public static final int[] HISTORY_COLUMN_WIDTHS = {55, 105, 75, 95, 65, 60, 290};
}
