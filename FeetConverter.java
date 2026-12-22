import java.util.Scanner;

// 14. Convert a distance in feet to yards and miles
class FeetConverter {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        int feetPerYard = 3;
        int yardsPerMile = 1760;

        System.out.print("Enter the distance in feet: ");
        double distanceInFeet = input.nextDouble();

        double distanceInYards = distanceInFeet / feetPerYard;
        double distanceInMiles = distanceInYards / yardsPerMile;

        System.out.println("The distance in feet is " + distanceInFeet + " while in yards is "
                + distanceInYards + " and in miles is " + distanceInMiles);

        input.close();
    }
}
