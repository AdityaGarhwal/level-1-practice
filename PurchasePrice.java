import java.util.Scanner;

// 15. Calculate the total purchase price
class PurchasePrice {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the unit price: ");
        double unitPrice = input.nextDouble();
        System.out.print("Enter the quantity: ");
        int quantity = input.nextInt();

        double totalPrice = unitPrice * quantity;

        System.out.println("The total purchase price is INR " + totalPrice + " if the quantity "
                + quantity + " and unit price is INR " + unitPrice);

        input.close();
    }
}
