import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// COMPOSITE PATTERN 
interface CartItem {
    String getName();
    double getPrice();
}

class Product implements CartItem {
    private String name;
    private double price;
    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }
    public String getName() { return name; }
    public double getPrice() { return price; }
}

class ProductBundle implements CartItem {
    private String bundleName;
    private List<CartItem> items = new ArrayList<>();
    public ProductBundle(String name) { this.bundleName = name; }
    public void addItem(CartItem item) { items.add(item); }
    public String getName() { return bundleName + " (Bundle)"; }
    public double getPrice() {
        return items.stream().mapToDouble(CartItem::getPrice).sum() * 0.9; 
    }
}

// OPEN/CLOSED PRINCIPLE (Shipping Strategies) 
interface ShippingStrategy {
    double calculate(double weight);
}

class StandardShipping implements ShippingStrategy {
    public double calculate(double weight) { return weight * 100.0; }
}

class ExpressShipping implements ShippingStrategy {
    public double calculate(double weight) { return weight * 250.0; }
}

// SINGLETON PATTERN 
class InventoryManager {
    private static InventoryManager instance;
    private int stock = 10; // used an small number to see the changes clearly.

    private InventoryManager() {}

    public static InventoryManager getInstance() {
        if (instance == null) { instance = new InventoryManager(); }
        return instance;
    }

    public void updateStock(int amount) {
        stock -= amount;
        System.out.println(">>> [Inventory] Items remaining in warehouse: " + stock);
    }
}

// MAIN APPLICATION WITH INPUT 
public class ECommerceApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        InventoryManager inventory = InventoryManager.getInstance();

        // Preset Items
        Product laptop = new Product("Laptop", 250000.0);
        Product mouse = new Product("Gaming Mouse", 4300.0);
        ProductBundle techKit = new ProductBundle("Pro-Gamer Kit");
        techKit.addItem(laptop);
        techKit.addItem(mouse);

        System.out.println("--- Welcome to the Our Store ---");
        System.out.println("1. Buy Individual Laptop (Rs.250000)");
        System.out.println("2. Buy Gaming Mouse (Rs.4300)");
        System.out.println("3. Buy Pro-Gamer Kit (Bundle - 10% Off!)");
        System.out.print("Select an option (1-3): ");
        
        int choice = scanner.nextInt();
        CartItem selectedItem;

        switch (choice) {
            case 1: selectedItem = laptop; break;
            case 2: selectedItem = mouse; break;
            case 3: selectedItem = techKit; break;
            default: 
                System.out.println("Invalid choice. Defaulting to Mouse.");
                selectedItem = mouse;
        }

        System.out.println("\nSelect Shipping Method:");
        System.out.println("1. Standard (Rs.100/kg)");
        System.out.println("2. Express (Rs.250/kg)");
        int shipChoice = scanner.nextInt();

        // decide which class to use at runtime
        ShippingStrategy strategy = (shipChoice == 2) ? new ExpressShipping() : new StandardShipping();

        System.out.print("Enter package weight in kg: ");
        double weight = scanner.nextDouble();

        double shippingCost = strategy.calculate(weight);
        double total = selectedItem.getPrice() + shippingCost;

        System.out.println("\n--- RECEIPT ---");
        System.out.println("Item: " + selectedItem.getName());
        System.out.println("Item Price: Rs." + selectedItem.getPrice());
        System.out.println("Shipping: Rs." + shippingCost);
        System.out.println("Total Amount: Rs." + total);
        
        // Singleton update
        inventory.updateStock(1);

        scanner.close();
    }
}


