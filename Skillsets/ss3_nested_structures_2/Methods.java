import java.util.Scanner;

public class Methods {

    public static void getRequirements() {
        System.out.println("\nDeveloper: Avionne E Douglas");
        System.out.println("Program counts, totals, and averages total number of user-entered exam scores.");
        System.out.println("Please enter exam scores between 0 and 100, inclusive.");
        System.out.println("Enter out of range number to end program. \nMust *ONLY* permit numeric entry.\n");
    }

    public static void calculateScore() {
        double total = 0.0;
        int count = 0;
        double score = 0.0;
        double average = 0.0;
        Scanner scnr = new Scanner(System.in);

        while (score >= 0 && score <= 100) {
            System.out.print("Enter exam score: ");

            // Inner loop to handle invalid input
            while (!scnr.hasNextDouble()) {
                System.out.println("Not a valid number!");
                System.out.println();  // This prints a blank line (paragraph space)
                System.out.print("Please try again. Enter exam score: ");
                scnr.next();  // Consume the invalid input
            }

            score = scnr.nextDouble();

            if (score >= 0 && score <= 100) {
                count = ++count;
                total = total + score;
            }
        }

        // To prevent division by zero if no valid scores were entered
        if (count > 0) {
            average = total / count;
            System.out.println("\nCount " + count);
            System.out.println("Total " + total);
            System.out.println("Average " + average);
        } else {
            System.out.println("No valid scores entered.");
        }
    }
}

