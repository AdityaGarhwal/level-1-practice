import java.util.Scanner;

// 9. Calculate the discount using user input
class UserFeeDiscount {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the fee: ");
        double fee = input.nextDouble();
        System.out.print("Enter the discount percent: ");
        double discountPercent = input.nextDouble();

        double discount = fee * discountPercent / 100;
        double discountedFee = fee - discount;

        System.out.println("The discount amount is INR " + discount
                + " and final discounted fee is INR " + discountedFee);

        input.close();
    }
}
