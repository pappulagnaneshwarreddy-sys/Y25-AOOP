package Case_Study_2_Online_Banking_System_LSP;

public class SavingsAccount extends BankAccount implements WithdrawableAccount {
    private final double minimumBalance;

    public SavingsAccount(String accountNumber, double balance, double minimumBalance) {
        super(accountNumber, balance);
        this.minimumBalance = minimumBalance;
    }

    public double getMinimumBalance() {
        return minimumBalance;
    }

    @Override
    public synchronized void withdraw(double amount) throws InsufficientFundsException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be strictly positive");
        }
        if (balance - amount < minimumBalance) {
            throw new InsufficientFundsException("Withdrawal declined: balance cannot fall below minimum balance of Rs. " + minimumBalance);
        }
        this.balance -= amount;
    }
}
