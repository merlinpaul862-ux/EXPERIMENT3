// Custom exception class
class MinimumBalanceException extends Exception {
    public MinimumBalanceException(String message) {
        super(message);
    }
}

// Bank account class
class BankAccount {
    private double balance;

    public BankAccount(double initialBalance) {
        this.balance = initialBalance;
    }

    // Withdraw method with minimum balance check
    public void withdraw(double amount) throws MinimumBalanceException {
        if (balance - amount < 1000) {
            throw new MinimumBalanceException("Withdrawal denied! Balance cannot go below ₹1000.");
        } else {
            balance -= amount;
            System.out.println("Withdrawal successful. New balance: ₹" + balance);
        }
    }

    // Display balance method (optional)
    public void displayBalance() {
        System.out.println("Current balance: ₹" + balance);
    }
}

// Main class
public class BankApp {
    public static void main(String[] args) {
        BankAccount account = new BankAccount(5000); // initial balance

        try {
            account.withdraw(4500); // trying to withdraw more than allowed
        } catch (MinimumBalanceException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Try a valid withdrawal
        try {
            account.withdraw(3000); // valid withdrawal
        } catch (MinimumBalanceException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Final balance
        account.displayBalance();
    }
}
