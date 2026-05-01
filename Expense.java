class ExpenseEntry extends Transaction {

    ExpenseEntry(double amount, String category, String date) {
        super(amount, category, date);
    }

    void apply(Account acc) {
        acc.balance = acc.balance - amount;
    }
}