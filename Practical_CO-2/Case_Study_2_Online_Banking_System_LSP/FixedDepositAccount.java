package Case_Study_2_Online_Banking_System_LSP;

import java.time.LocalDate;

/**
 * Fixed Deposit account does NOT implement WithdrawableAccount.
 * This guarantees compile-time LSP safety.
 */
public class FixedDepositAccount extends BankAccount {
    private final LocalDate maturityDate;
    private final double interestRate;

    public FixedDepositAccount(String accountNumber, double balance, double interestRate, LocalDate maturityDate) {
        super(accountNumber, balance);
        this.interestRate = interestRate;
        this.maturityDate = maturityDate;
    }

    public LocalDate getMaturityDate() {
        return maturityDate;
    }

    public double getInterestRate() {
        return interestRate;
    }
}
