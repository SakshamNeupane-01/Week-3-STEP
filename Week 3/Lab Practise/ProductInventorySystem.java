public class ProductInventorySystem {
    public static void main(String[] args) {
        // Create array of products
        Product[] products = new Product[5];

        products[0] = new Product("P001", "Laptop", 1200.0, 15, "TechSupply", "Electronics");
        products[1] = new Product("P002", "Smartphone", 800.0, 8, "MobileWorld", "Electronics");
        products[2] = new Product("P003", "Desk Chair", 150.0, 12, "FurniCo", "Furniture");
        products[3] = new Product("P004", "Pen Pack", 5.0, 25, "OfficeGoods", "Stationery");
        products[4] = new Product("P005", "Notebook", 3.0, 7, "OfficeGoods", "Stationery");

        // Display initial product info
        System.out.println("Initial Product Inventory:");
        for (Product p : products) {
            p.displayProductInfo();
        }

        // Stock management
        System.out.println("\nAdding and reducing stock:");
        products[1].addStock(5);        // Add 5 smartphones
        products[4].reduceStock(3);     // Reduce 3 notebooks
        products[2].reduceStock(15);    // Attempt to reduce more chairs than available

        // Check low stock products
        System.out.println("\nLow stock products:");
        Product.findLowStockProducts(products);

        // Calculate total inventory value
        double totalValue = Product.calculateTotalInventoryValue(products);
        System.out.printf("\nTotal inventory value: $%.2f\n", totalValue);

        // Update price for a product
        products[0].updatePrice(1100.0);
        System.out.println("\nAfter price update:");
        products[0].displayProductInfo();

        // Generate full inventory report
        System.out.println("\nInventory Report:");
        Product.generateInventoryReport(products);

        // Search for a product
        String searchName = "Notebook";
        System.out.println("\nSearching for product: " + searchName);
        Product found = Product.searchProduct(products, searchName);
        if (found != null) {
            System.out.println("Product found:");
            found.displayProductInfo();
        } else {
            System.out.println("Product not found.");
        }
    }
}

class Product {
    // Instance variables
    private String productId;
    private String productName;
    private double price;
    private int quantity;
    private String supplierName;
    private String category;

    // Static variables
    private static int totalProducts = 0;
    private static double totalInventoryValue = 0.0;
    private static int lowStockCount = 0;
    private static String[] categories = new String[100]; // simplistic category tracking
    private static int categoryCount = 0;

    // Constructor
    public Product(String productId, String productName, double price, int quantity,
                   String supplierName, String category) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
        this.supplierName = supplierName;
        this.category = category;
        totalProducts++;
        addCategory(category);
    }

    // Add new category if not present
    private void addCategory(String cat) {
        for (int i = 0; i < categoryCount; i++) {
            if (categories[i].equalsIgnoreCase(cat)) {
                return; // already added
            }
        }
        categories[categoryCount++] = cat;
    }

    // Instance methods
    public void addStock(int qty) {
        if (qty <= 0) {
            System.out.println("Add quantity must be positive.");
            return;
        }
        this.quantity += qty;
        System.out.printf("%d units added to %s. New quantity: %d\n", qty, productName, quantity);
    }

    public void reduceStock(int qty) {
        if (qty <= 0) {
            System.out.println("Reduce quantity must be positive.");
            return;
        }
        if (qty > this.quantity) {
            System.out.printf("Cannot reduce %d units from %s. Only %d available.\n", qty, productName, quantity);
            return;
        }
        this.quantity -= qty;
        System.out.printf("%d units reduced from %s. New quantity: %d\n", qty, productName, quantity);
    }

    public boolean isLowStock() {
        return this.quantity < 10;
    }

    public double calculateProductValue() {
        return price * quantity;
    }

    public void updatePrice(double newPrice) {
        if (newPrice <= 0) {
            System.out.println("Price must be positive.");
            return;
        }
        this.price = newPrice;
        System.out.printf("Price of %s updated to $%.2f\n", productName, price);
    }

    public void displayProductInfo() {
        System.out.printf("ID: %s | Name: %s | Price: $%.2f | Quantity: %d | Supplier: %s | Category: %s\n",
                productId, productName, price, quantity, supplierName, category);
    }

    // Static methods
    public static double calculateTotalInventoryValue(Product[] products) {
        double total = 0;
        for (Product p : products) {
            total += p.calculateProductValue();
        }
        totalInventoryValue = total;
        return total;
    }

    public static void findLowStockProducts(Product[] products) {
        lowStockCount = 0;
        for (Product p : products) {
            if (p.isLowStock()) {
                p.displayProductInfo();
                lowStockCount++;
            }
        }
        if (lowStockCount == 0) {
            System.out.println("No low stock products.");
        } else {
            System.out.println("Total low stock products: " + lowStockCount);
        }
    }

    public static void generateInventoryReport(Product[] products) {
        System.out.println("=== Inventory Report ===");
        for (Product p : products) {
            p.displayProductInfo();
        }
        System.out.printf("Total Products: %d\n", totalProducts);
        System.out.printf("Total Inventory Value: $%.2f\n", totalInventoryValue);
        System.out.println("Categories tracked:");
        for (int i = 0; i < categoryCount; i++) {
            System.out.println("- " + categories[i]);
        }
    }

    public static Product searchProduct(Product[] products, String productName) {
        for (Product p : products) {
            if (p.productName.equalsIgnoreCase(productName)) {
                return p;
            }
        }
        return null;
    }
}
