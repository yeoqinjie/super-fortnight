/** Lesson 4: while loop with a trace table. Rate and amounts are made up. */
public class SavingsGoal {
    public static void main(String[] args) {
        double balance = 1000.00;
        final double GOAL = 1200.00;
        final double MONTHLY_RATE = 0.025 / 12;   // 2.5% a year
        final double DEPOSIT = 50.00;
        int months = 0;

        while (balance < GOAL) {
            balance = balance + balance * MONTHLY_RATE + DEPOSIT;
            months++;
            System.out.printf("Month %d: $%.2f%n", months, balance);
        }
        System.out.println("Goal reached after " + months + " months.");
    }
}
