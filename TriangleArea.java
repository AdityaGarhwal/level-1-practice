import java.util.Scanner;

// 12. Find the area of a triangle in square inches and square cm
class TriangleArea {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        double cmPerInch = 2.54;

        System.out.print("Enter the base in inches: ");
        double base = input.nextDouble();
        System.out.print("Enter the height in inches: ");
        double height = input.nextDouble();

        double areaInSquareInches = 0.5 * base * height;
        double areaInSquareCm = areaInSquareInches * cmPerInch * cmPerInch;

        System.out.println("The area of the triangle in square inches is " + areaInSquareInches
                + " and in square centimeters is " + areaInSquareCm);

        input.close();
    }
}
