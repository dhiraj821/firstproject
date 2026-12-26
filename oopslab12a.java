class InvalidUserException extends Exception {
    InvalidUserException() {
        super("Invalid user.");
    }
}

class InsufficientBalanceException extends Exception {
    InsufficientBalanceException() {
        super("Insufficient balance.");
    }
}

class TransactionLimitException extends Exception {
    TransactionLimitException() {
        super("Transaction limit exceeded.");
    }
}

class Bank {
    double balance = 10000;
    double limit = 5000;

    void processTransaction(String user, double amount)
            throws InvalidUserException,
                   InsufficientBalanceException,
                   TransactionLimitException {

        if (!user.equals("Amit")) {
            throw new InvalidUserException();
        }

        if (amount > limit) {
            throw new TransactionLimitException();
        }

        if (amount > balance) {
            throw new InsufficientBalanceException();
        }

        balance -= amount;
        System.out.println("Transaction successful!");
        System.out.println("Remaining balance: " + balance);
    }
}

public class oopslab12a {
    public static void main(String[] args) {
        Bank bank = new Bank();

        String[] users = {"Amit", "Amit", "Amit", "Rahul"};
        double[] amounts = {3000, 6000, 4000, 1000};

        for (int i = 0; i < amounts.length; i++) {
            try {
                bank.processTransaction(users[i], amounts[i]);
            }
            catch (InvalidUserException |
                   InsufficientBalanceException |
                   TransactionLimitException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}