package Case_Study_2_Online_Banking_System_LSP;

/**
 * Dedicated contract for accounts supporting on-demand withdrawals.
 * Segregated to adhere strictly to LSP and ISP.
 */
public interface WithdrawableAccount {
    void withdraw(double amount) throws InsufficientFundsException;
}
