import java.util.Scanner;

/** Lesson 3: if / else if / else. Prices are made-up teaching figures. */
public class TicketPrice {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter your age: ");
        int age = in.nextInt();

        double price;
        if (age < 0) {
            System.out.println("Age cannot be negative.");
            return;
        } else if (age < 7) {
            price = 0.00;      // young children
        } else if (age < 13) {
            price = 8.00;      // children
        } else if (age < 60) {
            price = 15.00;     // adults
        } else {
            price = 9.00;      // seniors
        }
        System.out.printf("Your ticket costs $%.2f%n", price);
    }
}
