import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Create Scanner for input
        Scanner input = new Scanner(System.in);

        // Prompt for weekly income
        System.out.print("Enter your weekly income: $");
        double income = input.nextDouble();

        // Validate input
        if (income < 0) {
            System.out.println("Error: Income cannot be negative.");
            input.close();
            return;
        }

        // Determine tax rate based on income
        double taxRate;
        if (income < 500) {
            taxRate = 0.10; // 10%
        } else if (income < 1500) {
            taxRate = 0.15; // 15%
        } else if (income < 2500) {
            taxRate = 0.20; // 20%
        } else {
            taxRate = 0.30; // 30%
        }

        // Calculate tax withheld
        double taxWithheld = income * taxRate;

        // Display result
        System.out.printf("Weekly tax withheld: $%.2f\n", taxWithheld);

        // Close Scanner
        input.close();
    }
}