import java.util.Scanner;

// 8. Convert user-given kilometers to miles
class DistanceConverter {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        double kmPerMile = 1.6;

        System.out.print("Enter distance in km: ");
        double km = input.nextDouble();

        double miles = km / kmPerMile;

        System.out.println("The total miles is " + miles + " mile for the given " + km + " km");

        input.close();
    }
}
