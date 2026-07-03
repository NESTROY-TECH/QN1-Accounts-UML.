public abstract class Account implements Statement {
    protected String accountNumber;
    protected double balance;
    public Account(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }
    public String getAccountNumber() {
        return accountNumber;
    }
    public double getBalance() {
        return balance;
    }
    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive");
        }
        balance += amount;
    }
    public abstract boolean withdraw(double amount);
    @Override
    public String generateStatement() {
        return String.format("Account No: %s | Balance: %.2f", accountNumber, balance);
    }
}