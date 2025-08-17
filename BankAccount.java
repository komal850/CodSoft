package atmInterface;

public class BankAccount {
    private int balance;

    // Constructor
    public BankAccount(int initialBalance) {
        this.balance = initialBalance;
    }

    // Deposit money (returns message)
    public String deposit(int amount) {
        if (amount > 0) {
            balance += amount;
            return " Deposit successful! Amount: " + amount + 
                   "\n Updated Balance: " + balance;
        } else {
            return " Deposit failed! Amount must be greater than 0.";
        }
    }

    // Withdraw money (returns message)
    public String withdraw(int amount) {
        if (amount <= 0) {
            return " Withdrawal failed! Amount must be greater than 0.";
        } else if (amount > balance) {
            return " Withdrawal failed! Insufficient balance. " +
                   "Available: " + balance;
        } else {
            balance -= amount;
            return " Withdrawal successful! Amount: " + amount +
                   "\n Updated Balance: " + balance;
        }
    }

    // Check balance
    public int getBalance() {
        return balance;
    }
}
