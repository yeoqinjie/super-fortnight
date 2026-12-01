import java.util.Scanner;

/** Lesson 3: boundary values. Grade bands are made up for teaching. */
public class GradeBands {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter a score (0-100): ");
        int score = in.nextInt();

        if (score < 0 || score > 100) {
            System.out.println("Score must be between 0 and 100.");
            return;
        }

        String grade;
        if (score >= 80) {
            grade = "A";
        } else if (score >= 70) {
            grade = "B";
        } else if (score >= 60) {
            grade = "C";
        } else if (score >= 50) {
            grade = "D";
        } else {
            grade = "F";
        }
        System.out.println("Score " + score + " = grade " + grade);
        // Test the boundaries: 49, 50, 59, 60, 79, 80, 100, -1, 101
    }
}
