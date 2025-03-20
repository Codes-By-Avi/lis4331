
import java.util.Scanner;

public class ProductDemo {
    public static void main(String[] args) 
    {
        
        //initialize variable and scanner object
        String cd = "";
        String ds = "";
        double a = 0;
        Scanner sc = new Scanner(System.in);
        System.out.print("Developer: Avionne Douglas. This program usese getter and setter methods.\n");

        // Instantiate a product using the no-argument constructor
        System.out.println("///// Below are default constructor values: /////");
        Product p1 = new Product();
        System.out.println("\nCode = " + p1.getCode());
        System.out.println("Description = " + p1.getDescription());
        System.out.println("Price = " + p1.getPriceFormatted());

        System.out.println("\n////Below are user-entered values:////");

        //get user input
        System.out.print("\nCode: ");
        cd = sc.nextLine();

        System.out.print("Description: ");
        ds = sc.nextLine();

        System.out.print("Price = ");
        a = sc.nextDouble();

        Product p2 = new Product(cd,ds,a);
        System.out.println("\nCode = " + p2.getCode());
        System.out.println("Description = " + p2.getDescription());
        System.out.println("Price = " + p2.getPriceFormatted());

        // Using setter method to pass literal values
        System.out.println("\n//// Below using setter method to pass literal values, then print() method to display values: ////");
        p2.setCode("xyz789");
        p2.setDescription("Test Widget");
        p2.setPrice(89.99);
        p2.print();

    }
}
// Instantiate a product using the parameterized constructor
       /*  System.out.println("\n///// Below are user-entered values: /////");
        System.out.print("Code: ");
        String code = sc.nextLine();
        System.out.print("Description: ");
        String description = sc.nextLine();
        System.out.print("Price: ");
        double price = sc.nextDouble();
        sc.nextLine(); // Consume the newline character

        Product p2 = new Product(code, description, price);
        System.out.println("\nInside product constructor with parameters.");
        p2.print();

        // Using setter method to pass literal values
        System.out.println("\n//// Below using setter method to pass literal values, then print() method to display values: ////");
        p2.setCode("xyz789");
        p2.setDescription("Test Widget");
        p2.setPrice(89.99);
        p2.print();

        sc.close();
        */
