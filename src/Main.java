import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // declare variables: itemPrice, shippingCost, totalCost
        // prompt the user for the item price
        // check if the input is a valid double
        // if valid, read the price and clear buffer
        // if itemPrice is >= 100, shipping is free
        // otherwise, shipping is 2% of the price
        // calculate totalCost
        // display shippingCost and totalCost
        // if not valid, read invalid input as a String and display an error message

        Scanner in = new Scanner(System.in);
        double itemPrice;
        double shippingCost;
        double totalCost;

        System.out.print("Enter the price of the item: ");

        if (in.hasNextDouble()) {
            itemPrice = in.nextDouble();
            in.nextLine();

            if (itemPrice >= 100) {
                shippingCost = 0.0;
                System.out.println("Shipping is free!");
            } else {
                shippingCost = itemPrice * 0.02;
            }

            totalCost = itemPrice + shippingCost;
            System.out.println("Shipping Cost: $" + shippingCost);
            System.out.println("Total Price: $" + totalCost);
        } else {
            String trash = in.nextLine();
            System.out.println("Invalid input. Please enter a valid number.");
        }
    }
}