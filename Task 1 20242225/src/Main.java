import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Welcome To Simple Shop System");
        System.out.println("----------------------------------");

        System.out.print("Enter number of products: ");
        int number = input.nextInt();
        input.nextLine();

        String[] names = new String[number];
        double[] prices = new double[number];
        int[] quantities = new int[number];
        double[] totals = new double[number];

        double subtotal = 0;

        for (int i = 0; i < number; i++) {

            System.out.println("\nProduct " + (i + 1));

            System.out.print("Enter name: ");
            names[i] = input.nextLine();

            System.out.print("Enter price: ");
            prices[i] = input.nextDouble();

            while (prices[i] <= 0) {
                System.out.print("Price must be positive. Enter again: ");
                prices[i] = input.nextDouble();
            }

            System.out.print("Enter quantity: ");
            quantities[i] = input.nextInt();

            while (quantities[i] <= 0) {
                System.out.print("Quantity must be positive. Enter again: ");
                quantities[i] = input.nextInt();
            }

            input.nextLine();

            totals[i] = prices[i] * quantities[i];
            subtotal += totals[i];
        }

        double tax = subtotal * 0.14;

        double discount = 0;
        if (subtotal > 1000) {
            discount = subtotal * 0.15;
            System.out.println("\nYou got 15% discount!");
        } else if (subtotal > 500) {
            discount = subtotal * 0.10;
            System.out.println("\nYou got 10% discount!");
        } else {
            System.out.println("\nNo discount applied.");
        }

        double finalTotal = subtotal + tax - discount;

        // Finding most expensive product
        double maxPrice = prices[0];
        String expensiveProduct = names[0];

        for (int i = 1; i < number; i++) {
            if (prices[i] > maxPrice) {
                maxPrice = prices[i];
                expensiveProduct = names[i];
            }
        }

        System.out.println("\n============= RECEIPT =============");

        for (int i = 0; i < number; i++) {
            System.out.println("Product: " + names[i]);
            System.out.println("Price: " + prices[i]);
            System.out.println("Quantity: " + quantities[i]);
            System.out.println("Total: " + totals[i]);
            System.out.println("----------------------------");
        }

        System.out.println("Subtotal: " + subtotal);
        System.out.println("Tax (14%): " + tax);
        System.out.println("Discount: " + discount);
        System.out.println("Final Total: " + finalTotal);

        System.out.println("\nMost expensive product: " + expensiveProduct);
        System.out.println("===================================");

        input.close();
    }
}