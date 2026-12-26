
class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException() { super("Insufficient balance for this transaction."); }
    public InsufficientBalanceException(String message) { super(message); }
}
class DailyLimitExceededException extends Exception {
    public DailyLimitExceededException() { super("Daily transaction limit exceeded."); }
    public DailyLimitExceededException(String message) { super(message); }
}
class InvalidAccountException extends Exception {
    public InvalidAccountException() { super("Invalid account number."); }
    public InvalidAccountException(String message) { super(message); }
}
public class oopslab11b {
    public static void processTransaction(String accNumber, double amount, double balance, double dailyLimit) 
            throws InvalidAccountException, DailyLimitExceededException, InsufficientBalanceException {
        if (accNumber == null || !accNumber.equals("ACC12345")) {
            throw new InvalidAccountException("Error: Invalid account number provided.");
        }
        if (amount > dailyLimit) {
            throw new DailyLimitExceededException("Error: Transaction amount exceeds daily limit.");
        }
        if (amount > balance) {
            throw new InsufficientBalanceException("Error: Account has insufficient balance.");
        }        
        System.out.println("Transaction of $" + amount + " successful!");
    }
    public static void main(String[] args) {
        double balance = 5000.00;
        double dailyLimit = 2000.00;
        try {
            System.out.println("--- Test Case 1: Invalid Account ---");
            processTransaction("ACC99999", 500.00, balance, dailyLimit);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        try {
            System.out.println("\n--- Test Case 2: Daily Limit Exceeded ---");
            processTransaction("ACC12345", 2500.00, balance, dailyLimit);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        try {
            System.out.println("\n--- Test Case 3: Insufficient Balance ---");
            processTransaction("ACC12345", 6000.00, balance, dailyLimit);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        try {
            System.out.println("\n--- Test Case 4: Successful Transaction ---");
            processTransaction("ACC12345", 1000.00, balance, dailyLimit);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}