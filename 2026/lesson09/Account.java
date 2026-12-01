/** Lesson 9: throwing and catching exceptions. */
public class Account {
    private double balance;

    public Account(double balance) { this.balance = balance; }

    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        if (amount > balance) {
            throw new InsufficientFundsException(amount - balance);
        }
        balance -= amount;
    }

    public double getBalance() { return balance; }

    public static void main(String[] args) {
        Account acc = new Account(100);
        try {
            acc.withdraw(30);
            acc.withdraw(100);                 // throws
            System.out.println("not reached");
        } catch (InsufficientFundsException e) {
            System.out.println("Declined: " + e.getMessage());
        } finally {
            System.out.printf("Balance: $%.2f%n", acc.getBalance());
        }
    }
}
