package atmInterface;

public class ATM {
    private BankAccount account;

    public ATM(BankAccount account) {
        this.account = account;
    }

    public void deposit(int amount) {
        System.out.println("\n" + account.deposit(amount));
    }

    public void withdraw(int amount) {
        System.out.println("\n" + account.withdraw(amount));
    }

    public void checkBalance() {
        System.out.println("\n Current Balance: " + account.getBalance());
    }
}
