import java.util.Scanner;

// 13. Find the side of a square from its perimeter
class SquareSide {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        int numberOfSides = 4;

        System.out.print("Enter the perimeter: ");
        double perimeter = input.nextDouble();

        double side = perimeter / numberOfSides;

        System.out.println("The length of the side is " + side + " whose perimeter is " + perimeter);

        input.close();
    }
}
