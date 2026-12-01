package Case_Study_2_Online_Banking_System_LSP;

public class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);
    }
}
