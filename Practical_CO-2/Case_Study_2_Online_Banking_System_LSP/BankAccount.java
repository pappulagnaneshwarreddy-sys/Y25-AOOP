package Case_Study_2_Online_Banking_System_LSP;

/**
 * Base abstraction representing any bank account.
 * Every bank account has an account number, balance, and supports deposits.
 */
public abstract class BankAccount {
    private final String accountNumber;
    protected double balance;

    public BankAccount(String accountNumber, double initialBalance) {
        if (accountNumber == null || accountNumber.isBlank()) {
            throw new IllegalArgumentException("Account number cannot be null or empty");
        }
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative");
        }
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public synchronized double getBalance() {
        return balance;
    }

    public synchronized void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be strictly positive");
        }
        this.balance += amount;
    }
}
