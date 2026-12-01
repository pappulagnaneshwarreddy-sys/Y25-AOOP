package Case_Study_2_Online_Banking_System_LSP;

import java.time.LocalDate;
import java.util.List;

public class BankLSPDemo {

    // Demonstrates substitutability: Any WithdrawableAccount can be processed without surprises
    public static void processAtmWithdrawals(List<WithdrawableAccount> accounts, double amount) {
        System.out.println("Processing ATM batch withdrawals of Rs. " + amount);
        for (WithdrawableAccount account : accounts) {
            try {
                account.withdraw(amount);
                System.out.println("-> Withdrawal successful.");
            } catch (InsufficientFundsException e) {
                System.out.println("-> Declined: " + e.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("=== 1. DEMONSTRATING FAULTY DESIGN CRASH (LSP VIOLATION) ===");
        FaultyBankingDesign.LegacyBankAccount faultyFd = new FaultyBankingDesign.LegacyFixedDepositAccount(10000);
        FaultyBankingDesign.processMonthlyMaintenanceFee(faultyFd);

        System.out.println("\n=== 2. DEMONSTRATING REDESIGNED HIERARCHY (LSP COMPLIANT) ===");
        SavingsAccount savings = new SavingsAccount("SA-101", 5000, 1000);
        CurrentAccount current = new CurrentAccount("CA-202", 2000, 5000);
        FixedDepositAccount fd = new FixedDepositAccount("FD-303", 50000, 0.075, LocalDate.now().plusYears(1));

        // Substitutability demonstrated: Savings and Current substitute WithdrawableAccount cleanly
        List<WithdrawableAccount> withdrawableList = List.of(savings, current);
        processAtmWithdrawals(withdrawableList, 1500);

        // Substitutability demonstrated: All accounts (including FD) substitute BankAccount cleanly for deposits
        List<BankAccount> allAccounts = List.of(savings, current, fd);
        for (BankAccount acc : allAccounts) {
            acc.deposit(200);
            System.out.println("Deposited Rs. 200 into " + acc.getAccountNumber() + ". Balance: Rs. " + acc.getBalance());
        }
        System.out.println("\nSuccess: No instanceof checks needed and all subtypes honor their abstractions.");
    }
}
