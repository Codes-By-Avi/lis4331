import java.util.Scanner;

public class Methods 
{

    public static void getRequirements()
    {
    
        System.out.println("\nDeveloper: Avionne E Douglas");
        System.out.println("Non-OOP program calculates diameter, circumference and circle area.");
        System.out.println("Must use Java's built-in PI constant, printf(), and formatted to 2 decimal places.");
        System.out.println("Must *ONLY* permit numeric entry. \n");
    }

    
    public static void evaluateNumber()
    {
    Scanner scnr = new Scanner(System.in);
    double radius = 0.0;

    System.out.print("Enter circle radius: ");
    while(!scnr.hasNextDouble()){
        System.out.println("Not valid number!\n");
        scnr.next();
        System.out.print("Please try again. Enter circle radius: ");
    }

    radius = scnr.nextDouble();
    System.out.printf("\nCircle diameter: %.2f\nCircumference: " + "%.2f\nArea: %.2f\n", (2*radius), (2*Math.PI*radius), (Math.PI * radius * radius)  );
    
    }
}