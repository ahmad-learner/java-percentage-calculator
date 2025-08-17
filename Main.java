
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Percentage Calculator ===");

        // Input total marks
        System.out.print("Enter total marks: ");
        double totalMarks = sc.nextDouble();

        // Input obtained marks
        System.out.print("Enter obtained marks: ");
        double obtainedMarks = sc.nextDouble();

        // Validation
        if (obtainedMarks > totalMarks || totalMarks <= 0) {
            System.out.println("Invalid input! Obtained marks cannot be greater than total marks.");
        } else {
            // Calculate percentage
            double percentage = (obtainedMarks / totalMarks) * 100;

            // Output result
            System.out.printf("Your Percentage: %.2f%%\n", percentage);

            // Give grade message
            if (percentage >= 80) {
                System.out.println("Grade: A (Excellent)");
            } else if (percentage >= 60) {
                System.out.println("Grade: B (Good)");
            } else if (percentage >= 40) {
                System.out.println("Grade: C (Pass)");
            } else {
                System.out.println("Grade: F (Fail)");
            }
        }

        sc.close();
    }
}