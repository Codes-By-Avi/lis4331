
class Product 
{
    private String code;
    private String description;
    private double price;

    // No-argument constructor (default values)
    public Product() 
    {
        System.out.println("\nInside product default constructor.");
        code = "abc123";
        description = "My Widget";
        price = 49.99;
    }

    // Parameterized constructor
    public Product(String code, String description, double price) 
    {
        System.out.println("\nInside product constructor with parameters.");
        this.code = code;
        this.description = description;
        this.price = price;
    }

    // Setter methods
    public void setCode(String code) {
        this.code = code;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    // Getter methods
    public String getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    public String getPriceFormatted() {
        return String.format("$%.2f", price);
    }

    // Print method
    public void print() {
        System.out.println("\nCode: " + code + ", Description: " + description + ", Price: " + getPriceFormatted());
    }
}
