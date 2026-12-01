package Case_Study_2_Online_Banking_System_LSP;

// Demonstrates the initial faulty design that violates the Liskov Substitution Principle
public class FaultyBankingDesign {

    public static class LegacyBankAccount {
        protected double balance;

        public LegacyBankAccount(double balance) {
            this.balance = balance;
        }

        public double getBalance() {
            return balance;
        }

        public void withdraw(double amount) throws Exception {
            if (amount <= 0) throw new IllegalArgumentException("Amount must be positive");
            if (amount > balance) throw new Exception("Insufficient balance");
            this.balance -= amount;
        }
    }

    // LSP VIOLATION 1: Subtype throws unexpected runtime exception
    public static class LegacyFixedDepositAccount extends LegacyBankAccount {
        public LegacyFixedDepositAccount(double balance) {
            super(balance);
        }

        @Override
        public void withdraw(double amount) {
            throw new UnsupportedOperationException("LSP VIOLATION: Fixed Deposit accounts do not support withdrawals!");
        }
    }

    // Demonstrates how the LSP violation breaks client code
    public static void processMonthlyMaintenanceFee(LegacyBankAccount account) {
        try {
            account.withdraw(50); // Caller expects all accounts to support withdrawal
            System.out.println("Fee deducted. Balance: " + account.getBalance());
        } catch (UnsupportedOperationException e) {
            System.err.println("CRASH! Client failed due to LSP violation: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Normal banking exception: " + e.getMessage());
        }
    }
}
