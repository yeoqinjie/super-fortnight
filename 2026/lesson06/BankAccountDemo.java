public class BankAccountDemo {
    public static void main(String[] args) {
        BankAccount a = new BankAccount("Mei Ling", 200.00);
        BankAccount b = a;                      // same object, two references
        a.deposit(50);
        System.out.println(b);                  // Mei Ling: $250.00
        System.out.println("Withdraw 300 ok? " + a.withdraw(300));
        System.out.println("Withdraw 100 ok? " + a.withdraw(100));
        System.out.println(a);
    }
}
