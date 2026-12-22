import java.util.Scanner;

// 16. Find the maximum number of handshakes
class Handshakes {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the number of students: ");
        int numberOfStudents = input.nextInt();

        long handshakes = (long) numberOfStudents * (numberOfStudents - 1) / 2;

        System.out.println("The maximum number of possible handshakes is " + handshakes);

        input.close();
    }
}
