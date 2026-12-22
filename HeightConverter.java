import java.util.Scanner;

// 10. Convert height from cm to feet and inches
class HeightConverter {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        double cmPerInch = 2.54;
        int inchesPerFoot = 12;

        System.out.print("Enter your height in cm: ");
        double height = input.nextDouble();

        double totalInches = height / cmPerInch;
        int feet = (int) (totalInches / inchesPerFoot);
        double inches = totalInches % inchesPerFoot;

        System.out.println("Your Height in cm is " + height + " while in feet is " + feet
                + " and inches is " + inches);

        input.close();
    }
}
