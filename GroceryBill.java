package option2;
import java.util.Scanner;

public class GroceryBill {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Prompt for coupon amount
        System.out.print("Enter coupon amount as a decimal (e.g., 0.10): ");
        double coupon = input.nextDouble();

        // Validate coupon range
        if (coupon <= 0 || coupon > 1) {
            coupon = 0.10;
            System.out.println("Invalid coupon value. Defaulting to 10%.");
        }

        // Prompt for weekly grocery bills
        double[] weeklyBills = new double[4];
        for (int i = 0; i < 4; i++) {
            System.out.print("Enter grocery bill for week " + (i + 1) + ": ");
            weeklyBills[i] = input.nextDouble();
        }

        // Calculate totals
        double monthlyTotal = 0;
        for (double bill : weeklyBills) {
            monthlyTotal += bill;
        }
        double weeklyAverage = monthlyTotal / 4;

        // Apply coupon
        double discountedMonthlyTotal = monthlyTotal - (monthlyTotal * coupon);
        double discountedWeeklyAverage = discountedMonthlyTotal / 4;

        // Display results
        System.out.printf("\nMonthly Total (no coupon): $%.2f\n", monthlyTotal);
        System.out.printf("Weekly Average (no coupon): $%.2f\n", weeklyAverage);
        System.out.printf("Monthly Total (with coupon): $%.2f\n", discountedMonthlyTotal);
        System.out.printf("Weekly Average (with coupon): $%.2f\n", discountedWeeklyAverage);

        input.close();
    }
}

