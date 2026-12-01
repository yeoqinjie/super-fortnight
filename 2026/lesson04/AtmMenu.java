import java.util.Scanner;

/** Lesson 4: do-while menu loop with input validation. */
public class AtmMenu {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double balance = 500.00;
        int choice;

        do {
            System.out.println("\n1) Check balance  2) Deposit  3) Withdraw  4) Exit");
            System.out.print("Choose: ");
            choice = in.nextInt();

            switch (choice) {
                case 1 -> System.out.printf("Balance: $%.2f%n", balance);
                case 2 -> {
                    System.out.print("Amount: $");
                    double amount = in.nextDouble();
                    if (amount > 0) {
                        balance += amount;
                    } else {
                        System.out.println("Amount must be positive.");
                    }
                }
                case 3 -> {
                    System.out.print("Amount: $");
                    double amount = in.nextDouble();
                    if (amount <= 0) {
                        System.out.println("Amount must be positive.");
                    } else if (amount > balance) {
                        System.out.println("Insufficient funds.");
                    } else {
                        balance -= amount;
                    }
                }
                case 4 -> System.out.println("Goodbye.");
                default -> System.out.println("Please choose 1 to 4.");
            }
        } while (choice != 4);
    }
}
