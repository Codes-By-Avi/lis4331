import java.util.Scanner;

public class TravelTime {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        char continueProgram = 'n';

        System.out.println("Developer: Avionne Douglas.");
        System.out.println();
        System.out.println("Program calculates approximate travel time.");
        System.out.println();
        System.out.println("Prompt user to enter miles and miles per hour (accepts double values).");
        System.out.println();
        System.out.println("*Must* perform data validation:");
        System.out.println("  a. only numbers");
        System.out.println("  b. miles range ( > 0 and no more than 3000)");
        System.out.println("  c. MPH range ( > 0 and no more than 100).");
        System.out.println();
        System.out.println("Display approximate travel time in hours and minutes.");
        System.out.println("Hint: Use integer arithmetic, and division and modulus operators to calculate hours and minutes.");
        System.out.println();

        do {
            double miles;
            while (true) {
                System.out.print("\nEnter miles: ");
                if (scanner.hasNextDouble()) {
                    miles = scanner.nextDouble();
                    if (miles > 0 && miles <= 3000) {
                        break;
                    } else {
                        System.out.println("Miles must be between 1 and 3000, inclusive. Please try again.\n");
                    }
                } else {
                    scanner.next(); // Clear the invalid input
                    System.out.println("Please enter a valid number.\n");
                }
            }

            double mph;
            while (true) {
                System.out.print("Enter MPH: ");
                if (scanner.hasNextDouble()) {
                    mph = scanner.nextDouble();
                    if (mph > 0 && mph <= 100) {
                        break;
                    } else {
                        System.out.println("MPH must be between 1 and 100, inclusive. Please try again.\n");
                    }
                } else {
                    scanner.next(); // Clear the invalid input
                    System.out.println("Please enter a valid number.\n");
                }
            }

            // Calculate hours and minutes using integer arithmetic
            int travelTimeHours = (int) miles / (int) mph;
            int travelTimeMinutes = (int) ((miles / mph - travelTimeHours) * 60);

            System.out.println("\nEstimated travel time: " + travelTimeHours + " hr(s) " + travelTimeMinutes + " min(s)");

            System.out.print("\nContinue? (y/n): ");
            continueProgram = scanner.next().charAt(0);
        } while (continueProgram == 'y' || continueProgram == 'Y');
    }
}

