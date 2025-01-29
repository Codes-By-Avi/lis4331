import java.util.Scanner;

public class Methods {

    public static void getRequirements() {
        System.out.println("\nDeveloper: Avionne E Douglas");
        System.out.println("Program determines if first number is multiple of second number, prints result.");
        System.out.println("Example: 2, 4, 6, 8, are multiples of 2.");
        System.out.println("1) Use integers. 2) Use printf() function to print. \nMust *ONLY* permit integer entry.\n");
    }

    public static void evaluateNumber() {
        int num1 = 0;
        int num2 = 0;
        boolean isMultiple = false;
        Scanner scnr = new Scanner(System.in);

        System.out.print("Num1: ");
        while (num1 == 0) {
            try {
                num1 = scnr.nextInt();
            } catch (Exception e) {
                System.out.print("Not a valid integer!\n\nPlease try again. Enter Num1: ");
                scnr.next(); // Consume the invalid input
            }
        }

        System.out.print("Num2: ");
        while (num2 == 0) {
            try {
                num2 = scnr.nextInt();
            } catch (Exception e) {
                System.out.print("Not a valid integer!.\n\nPlease try again. Enter Num2: ");
                scnr.next(); // Consume the invalid input
            }
        }

        if (num1 % num2 == 0) {
            isMultiple = true;
            int num3 = num1 / num2;
            System.out.println("\n" + num1 + " is a multiple of " + num2);
            System.out.println("The product of " + num3 + " and " + num2 + " is " + num1);
        }
    }
}
