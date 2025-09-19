import java.util.Scanner;

public class OnlineShoppingCartSystem {
    public static void main(String[] args) {
        // Initialize products (at least 10)
        Product[] products = new Product[10];
        products[0] = new Product("P001", "Laptop", 999.99, "Electronics", 5);
        products[1] = new Product("P002", "Smartphone", 699.99, "Electronics", 10);
        products[2] = new Product("P003", "Jeans", 49.99, "Clothing", 20);
        products[3] = new Product("P004", "T-Shirt", 19.99, "Clothing", 30);
        products[4] = new Product("P005", "Coffee Maker", 89.99, "Home Appliances", 7);
        products[5] = new Product("P006", "Blender", 39.99, "Home Appliances", 8);
        products[6] = new Product("P007", "Book - Java Programming", 29.99, "Books", 15);
        products[7] = new Product("P008", "Book - Data Structures", 34.99, "Books", 12);
        products[8] = new Product("P009", "Headphones", 59.99, "Electronics", 25);
        products[9] = new Product("P010", "Sneakers", 79.99, "Footwear", 18);

        Scanner scanner = new Scanner(System.in);

        // Create a shopping cart for the customer
        System.out.print("Enter customer name: ");
        String customerName = scanner.nextLine();
        ShoppingCart cart = new ShoppingCart("CART001", customerName, 10); // max 10 products

        boolean exit = false;

        while (!exit) {
            System.out.println("\n--- Online Shopping Cart Menu ---");
            System.out.println("1. Browse All Products");
            System.out.println("2. Browse Products by Category");
            System.out.println("3. Add Product to Cart");
            System.out.println("4. Remove Product from Cart");
            System.out.println("5. View Cart");
            System.out.println("6. Checkout");
            System.out.println("7. Exit");
            System.out.print("Select an option: ");

            int choice = -1;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid input. Try again.");
                continue;
            }

            switch (choice) {
                case 1:
                    displayProducts(products);
                    break;
                case 2:
                    System.out.print("Enter category to browse: ");
                    String category = scanner.nextLine();
                    Product[] categoryProducts = Product.getProductsByCategory(products, category);
                    if (categoryProducts.length == 0) {
                        System.out.println("No products found in category '" + category + "'");
                    } else {
                        displayProducts(categoryProducts);
                    }
                    break;
                case 3:
                    System.out.print("Enter Product ID to add: ");
                    String addId = scanner.nextLine();
                    Product productToAdd = Product.findProductById(products, addId);
                    if (productToAdd == null) {
                        System.out.println("Product not found.");
                        break;
                    }
                    System.out.print("Enter quantity to add: ");
                    int qtyToAdd = Integer.parseInt(scanner.nextLine());
                    if (qtyToAdd <= 0) {
                        System.out.println("Quantity must be positive.");
                        break;
                    }
                    if (qtyToAdd > productToAdd.getStockQuantity()) {
                        System.out.println("Only " + productToAdd.getStockQuantity() + " units available.");
                        break;
                    }
                    cart.addProduct(productToAdd, qtyToAdd);
                    break;
                case 4:
                    System.out.print("Enter Product ID to remove from cart: ");
                    String removeId = scanner.nextLine();
                    cart.removeProduct(removeId);
                    break;
                case 5:
                    cart.displayCart();
                    break;
                case 6:
                    cart.checkout();
                    break;
                case 7:
                    exit = true;
                    System.out.println("Thank you for shopping with us!");
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }

        scanner.close();
    }

    public static void displayProducts(Product[] products) {
        System.out.println("\n--- Products List ---");
        for (Product p : products) {
            p.displayProductInfo();
            System.out.println("----------------------");
        }
    }
}

class Product {
    private String productId;
    private String productName;
    private double price;
    private String category;
    private int stockQuantity;

    // Static variables
    private static int totalProducts = 0;
    private static String[] categories = {"Electronics", "Clothing", "Home Appliances", "Books", "Footwear"};

    public Product(String productId, String productName, double price, String category, int stockQuantity) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.category = category;
        this.stockQuantity = stockQuantity;
        totalProducts++;
    }

    // Getters
    public String getProductId() {
        return productId;
    }
    public String getProductName() {
        return productName;
    }
    public double getPrice() {
        return price;
    }
    public String getCategory() {
        return category;
    }
    public int getStockQuantity() {
        return stockQuantity;
    }

    // Reduce stock quantity after purchase
    public void reduceStock(int quantity) {
        if (quantity > stockQuantity) {
            System.out.println("Insufficient stock to reduce.");
            return;
        }
        stockQuantity -= quantity;
    }

    // Increase stock quantity (e.g., on remove from cart)
    public void increaseStock(int quantity) {
        stockQuantity += quantity;
    }

    public void displayProductInfo() {
        System.out.printf("ID: %s | Name: %s | Category: %s | Price: $%.2f | Stock: %d\n",
                productId, productName, category, price, stockQuantity);
    }

    // Static methods
    public static Product findProductById(Product[] products, String productId) {
        for (Product p : products) {
            if (p != null && p.getProductId().equalsIgnoreCase(productId)) {
                return p;
            }
        }
        return null;
    }

    public static Product[] getProductsByCategory(Product[] products, String category) {
        int count = 0;
        for (Product p : products) {
            if (p != null && p.getCategory().equalsIgnoreCase(category)) {
                count++;
            }
        }
        Product[] result = new Product[count];
        int idx = 0;
        for (Product p : products) {
            if (p != null && p.getCategory().equalsIgnoreCase(category)) {
                result[idx++] = p;
            }
        }
        return result;
    }
}

class ShoppingCart {
    private String cartId;
    private String customerName;
    private Product[] products;
    private int[] quantities;
    private double cartTotal;
    private int productCount;

    public ShoppingCart(String cartId, String customerName, int maxProducts) {
        this.cartId = cartId;
        this.customerName = customerName;
        this.products = new Product[maxProducts];
        this.quantities = new int[maxProducts];
        this.cartTotal = 0;
        this.productCount = 0;
    }

    public void addProduct(Product product, int quantity) {
        if (productCount == products.length) {
            System.out.println("Cart is full, cannot add more products.");
            return;
        }

        // Check if product already in cart, then update quantity
        for (int i = 0; i < productCount; i++) {
            if (products[i].getProductId().equalsIgnoreCase(product.getProductId())) {
                if (quantity > product.getStockQuantity()) {
                    System.out.println("Not enough stock available.");
                    return;
                }
                quantities[i] += quantity;
                product.reduceStock(quantity);
                System.out.println(quantity + " more units added to existing product in cart.");
                calculateTotal();
                return;
            }
        }

        // Add new product
        if (quantity > product.getStockQuantity()) {
            System.out.println("Not enough stock available.");
            return;
        }
        products[productCount] = product;
        quantities[productCount] = quantity;
        product.reduceStock(quantity);
        productCount++;
        System.out.println(quantity + " units of " + product.getProductName() + " added to cart.");
        calculateTotal();
    }

    public void removeProduct(String productId) {
        for (int i = 0; i < productCount; i++) {
            if (products[i].getProductId().equalsIgnoreCase(productId)) {
                Product prod = products[i];
                int qty = quantities[i];

                // Return stock to product
                prod.increaseStock(qty);

                // Remove product and quantity from arrays
                for (int j = i; j < productCount - 1; j++) {
                    products[j] = products[j + 1];
                    quantities[j] = quantities[j + 1];
                }
                products[productCount - 1] = null;
                quantities[productCount - 1] = 0;
                productCount--;
                System.out.println("Product " + productId + " removed from cart.");
                calculateTotal();
                return;
            }
        }
        System.out.println("Product not found in cart.");
    }

    public void calculateTotal() {
        cartTotal = 0;
        for (int i = 0; i < productCount; i++) {
            cartTotal += products[i].getPrice() * quantities[i];
        }
    }

    public void displayCart() {
        if (productCount == 0) {
            System.out.println("Your cart is empty.");
            return;
        }
        System.out.println("\n--- Shopping Cart for " + customerName + " ---");
        for (int i = 0; i < productCount; i++) {
            System.out.printf("%s (ID: %s) - Qty: %d - Unit Price: $%.2f - Subtotal: $%.2f\n",
                    products[i].getProductName(), products[i].getProductId(),
                    quantities[i], products[i].getPrice(),
                    quantities[i] * products[i].getPrice());
        }
        System.out.printf("Cart Total: $%.2f\n", cartTotal);
    }

    public void checkout() {
        if (productCount == 0) {
            System.out.println("Cart is empty. Add items before checkout.");
            return;
        }
        System.out.println("\nChecking out cart for " + customerName + "...");
        displayCart();
        System.out.println("Thank you for your purchase!");
        // Clear cart after checkout
        for (int i = 0; i < productCount; i++) {
            products[i] = null;
            quantities[i] = 0;
        }
        productCount = 0;
        cartTotal = 0;
    }
}
