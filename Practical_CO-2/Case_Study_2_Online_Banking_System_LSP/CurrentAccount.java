package Case_Study_2_Online_Banking_System_LSP;

public class CurrentAccount extends BankAccount implements WithdrawableAccount {
    private final double overdraftLimit;

    public CurrentAccount(String accountNumber, double balance, double overdraftLimit) {
        super(accountNumber, balance);
        this.overdraftLimit = overdraftLimit;
    }

    public double getOverdraftLimit() {
        return overdraftLimit;
    }

    @Override
    public synchronized void withdraw(double amount) throws InsufficientFundsException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be strictly positive");
        }
        if (balance - amount < -overdraftLimit) {
            throw new InsufficientFundsException("Withdrawal declined: overdraft limit of Rs. " + overdraftLimit + " exceeded");
        }
        this.balance -= amount;
    }
}
