public class VehicleRentalSystem {
    public static void main(String[] args) {
        // Set company name (static)
        Vehicle.setCompanyName("Speedy Rentals");

        // Create multiple vehicles (instance objects)
        Vehicle v1 = new Vehicle("Toyota", "Camry", 50);
        Vehicle v2 = new Vehicle("Honda", "Civic", 40);
        Vehicle v3 = new Vehicle("Ford", "Escape", 60);

        // Display initial info
        v1.displayVehicleInfo();
        v2.displayVehicleInfo();
        v3.displayVehicleInfo();

        // Rent vehicles for different days
        System.out.println("\nRenting vehicles:");
        v1.rentVehicle(3); // Rent Toyota Camry for 3 days
        v2.rentVehicle(5); // Rent Honda Civic for 5 days
        v3.rentVehicle(0); // Attempt to rent for 0 days (invalid)

        // Try renting an already rented vehicle
        v1.rentVehicle(2);

        // Display info after renting
        System.out.println("\nAfter renting:");
        v1.displayVehicleInfo();
        v2.displayVehicleInfo();
        v3.displayVehicleInfo();

        // Return a vehicle
        System.out.println("\nReturning vehicles:");
        v1.returnVehicle();

        // Rent again after returning
        v1.rentVehicle(4);

        // Display info after return & new rent
        System.out.println("\nAfter return and re-renting:");
        v1.displayVehicleInfo();

        // Display company-wide stats (static info)
        System.out.println("\nCompany Stats:");
        Vehicle.displayCompanyStats();
    }
}

class Vehicle {
    // Instance variables (unique per vehicle)
    private String vehicleId;
    private String brand;
    private String model;
    private double rentPerDay;
    private boolean isAvailable;
    private int totalRentalDays;  // How many days this vehicle has been rented

    // Static variables (shared among all vehicles)
    private static int totalVehicles = 0;
    private static double totalRevenue = 0;
    private static String companyName = "Default Rentals";
    private static int rentalDays = 0;

    private static int idCounter = 1;

    // Constructor
    public Vehicle(String brand, String model, double rentPerDay) {
        this.vehicleId = generateVehicleId();
        this.brand = brand;
        this.model = model;
        this.rentPerDay = rentPerDay;
        this.isAvailable = true;
        this.totalRentalDays = 0;
        totalVehicles++;
    }

    // Generate unique vehicle ID
    private static String generateVehicleId() {
        return "V" + String.format("%03d", idCounter++);
    }

    // Instance method: rent vehicle for given days
    public void rentVehicle(int days) {
        if (days <= 0) {
            System.out.println("Rental days must be positive.");
            return;
        }
        if (!isAvailable) {
            System.out.println(brand + " " + model + " (ID: " + vehicleId + ") is currently rented out.");
            return;
        }
        double rentAmount = calculateRent(days);
        isAvailable = false;
        totalRentalDays += days;
        rentalDays += days;
        totalRevenue += rentAmount;

        System.out.printf("%s %s (ID: %s) rented for %d days. Rent: $%.2f\n",
                brand, model, vehicleId, days, rentAmount);
    }

    // Instance method: return vehicle
    public void returnVehicle() {
        if (isAvailable) {
            System.out.println(brand + " " + model + " (ID: " + vehicleId + ") is already available.");
            return;
        }
        isAvailable = true;
        System.out.printf("%s %s (ID: %s) has been returned and is now available.\n",
                brand, model, vehicleId);
    }

    // Calculate rent for given days (does NOT update revenue here to avoid double counting)
    private double calculateRent(int days) {
        return rentPerDay * days;
    }

    // Static methods for company info
    public static void setCompanyName(String name) {
        companyName = name;
    }

    public static double getTotalRevenue() {
        return totalRevenue;
    }

    public static double getAverageRentPerDay() {
        if (rentalDays == 0) return 0;
        return totalRevenue / rentalDays;
    }

    public static void displayCompanyStats() {
        System.out.println("Company: " + companyName);
        System.out.println("Total Vehicles: " + totalVehicles);
        System.out.printf("Total Revenue: $%.2f\n", totalRevenue);
        System.out.println("Total Rental Days (all vehicles): " + rentalDays);
        System.out.printf("Average Rent Per Day: $%.2f\n", getAverageRentPerDay());
    }

    // Display vehicle details & rental history
    public void displayVehicleInfo() {
        System.out.printf("Vehicle ID: %s | Brand: %s | Model: %s | Rent/Day: $%.2f | Available: %s | Total Rental Days: %d\n",
                vehicleId, brand, model, rentPerDay, isAvailable ? "Yes" : "No", totalRentalDays);
    }
}
