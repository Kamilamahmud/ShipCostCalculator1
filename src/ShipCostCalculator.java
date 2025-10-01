import java.util.Scanner;

public class ShipCostCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Ask user for item price
        System.out.print("Enter the price of the item: $");
        double price = input.nextDouble();

        double shippingCost;
        if (price >= 100) {
            shippingCost = 0;  // Free shipping
        } else {
            shippingCost = price * 0.02;  // 2% shipping fee
        }

        double totalPrice = price + shippingCost;

        // Output results
        System.out.printf("Shipping cost: $%.2f%n", shippingCost);
        System.out.printf("Total price: $%.2f%n", totalPrice);

        input.close();
    }
}