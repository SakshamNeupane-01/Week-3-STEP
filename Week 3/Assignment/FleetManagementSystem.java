import java.util.ArrayList;
import java.util.List;

public class FleetManagementSystem {
    public static void main(String[] args) {
        Vehicle.setCompanyName("FastTrans Logistics");

        // Create vehicles
        Car car1 = new Car("V001", "Toyota", "Camry", 2019, 45000, "Petrol", "Available", 5);
        Bus bus1 = new Bus("V002", "Volvo", "9700", 2018, 120000, "Diesel", "Available", 50);
        Truck truck1 = new Truck("V003", "Scania", "R-Series", 2020, 90000, "Diesel", "Available", 15000);

        // Add vehicles to fleet
        Vehicle.addVehicle(car1);
        Vehicle.addVehicle(bus1);
        Vehicle.addVehicle(truck1);

        // Create drivers
        Driver d1 = new Driver("D001", "John Doe", "Car License");
        Driver d2 = new Driver("D002", "Jane Smith", "Bus License");
        Driver d3 = new Driver("D003", "Mike Johnson", "Truck License");

        // Assign drivers
        car1.assignDriver(d1);
        bus1.assignDriver(d2);
        truck1.assignDriver(d3);

        // Simulate trips
        car1.runTrip(100, 8);   // 100 km, 8 liters fuel
        bus1.runTrip(200, 25);
        truck1.runTrip(150, 30);

        // Maintenance scheduling
        car1.scheduleMaintenance();
        bus1.scheduleMaintenance();
        truck1.scheduleMaintenance();

        // Display vehicle info
        System.out.println(car1);
        System.out.println(bus1);
        System.out.println(truck1);

        // Fleet summary
        System.out.println("\nFleet Utilization: " + Vehicle.getFleetUtilization() + "%");
        System.out.printf("Total Fleet Value: $%.2f\n", Vehicle.getFleetValue());
        System.out.printf("Total Fuel Consumption: %.2f liters\n", Vehicle.getTotalFuelConsumption());

        // Maintenance cost calculation (dummy example)
        System.out.printf("Total Maintenance Cost: $%.2f\n", Vehicle.calculateTotalMaintenanceCost());

        // Vehicles by type
        List<Vehicle> buses = Vehicle.getVehiclesByType("Bus");
        System.out.println("\nBuses in Fleet:");
        buses.forEach(System.out::println);
    }
}

// Base Vehicle class
abstract class Vehicle {
    protected String vehicleId;
    protected String brand;
    protected String model;
    protected int year;
    protected double mileage; // in km
    protected String fuelType;
    protected String currentStatus;
    protected Driver assignedDriver;

    // Fleet-wide data
    protected static int totalVehicles = 0;
    protected static double fleetValue = 0;
    protected static String companyName;
    protected static double totalFuelConsumption = 0;
    protected static List<Vehicle> fleet = new ArrayList<>();

    public Vehicle(String vehicleId, String brand, String model, int year, double mileage, String fuelType, String currentStatus) {
        this.vehicleId = vehicleId;
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.mileage = mileage;
        this.fuelType = fuelType;
        this.currentStatus = currentStatus;
        this.assignedDriver = null;
        totalVehicles++;
    }

    public static void setCompanyName(String name) {
        companyName = name;
    }

    public static void addVehicle(Vehicle v) {
        fleet.add(v);
        fleetValue += v.getVehicleValue();
    }

    public void assignDriver(Driver driver) {
        this.assignedDriver = driver;
        driver.assignVehicle(this);
        System.out.println("Driver " + driver.driverName + " assigned to vehicle " + vehicleId);
    }

    public void scheduleMaintenance() {
        if (checkServiceDue()) {
            System.out.println("Vehicle " + vehicleId + " requires maintenance.");
            // In real system, schedule maintenance here
        } else {
            System.out.println("Vehicle " + vehicleId + " does not require maintenance now.");
        }
    }

    public abstract double getVehicleValue();

    public abstract double calculateRunningCost();

    public void updateMileage(double km) {
        if (km > 0) {
            mileage += km;
        }
    }

    public boolean checkServiceDue() {
        // Example: maintenance every 10000 km
        return mileage % 10000 < 100;
    }

    public void runTrip(double km, double fuelConsumed) {
        System.out.println("Running trip for vehicle " + vehicleId + ": " + km + " km, Fuel used: " + fuelConsumed + " liters");
        updateMileage(km);
        totalFuelConsumption += fuelConsumed;
        if (assignedDriver != null) {
            assignedDriver.incrementTrips();
        }
        currentStatus = "In Use";
    }

    public static double getFleetValue() {
        return fleetValue;
    }

    public static double getTotalFuelConsumption() {
        return totalFuelConsumption;
    }

    public static double getFleetUtilization() {
        if (fleet.isEmpty()) return 0;
        int inUseCount = 0;
        for (Vehicle v : fleet) {
            if ("In Use".equalsIgnoreCase(v.currentStatus)) {
                inUseCount++;
            }
        }
        return (inUseCount * 100.0) / fleet.size();
    }

    public static double calculateTotalMaintenanceCost() {
        // Dummy example: $500 per vehicle needing maintenance
        double totalCost = 0;
        for (Vehicle v : fleet) {
            if (v.checkServiceDue()) {
                totalCost += 500;
            }
        }
        return totalCost;
    }

    public static List<Vehicle> getVehiclesByType(String type) {
        List<Vehicle> list = new ArrayList<>();
        for (Vehicle v : fleet) {
            if (v.getClass().getSimpleName().equalsIgnoreCase(type)) {
                list.add(v);
            }
        }
        return list;
    }

    @Override
    public String toString() {
        return String.format("%s [ID=%s, Brand=%s, Model=%s, Year=%d, Mileage=%.1f km, Fuel=%s, Status=%s, Driver=%s]",
                getClass().getSimpleName(), vehicleId, brand, model, year, mileage, fuelType, currentStatus,
                assignedDriver != null ? assignedDriver.driverName : "None");
    }
}

// Car class
class Car extends Vehicle {
    private int seatingCapacity;

    public Car(String vehicleId, String brand, String model, int year, double mileage, String fuelType, String currentStatus, int seatingCapacity) {
        super(vehicleId, brand, model, year, mileage, fuelType, currentStatus);
        this.seatingCapacity = seatingCapacity;
    }

    @Override
    public double getVehicleValue() {
        // Simplified depreciation
        return 20000 - (yearDifference() * 1000);
    }

    @Override
    public double calculateRunningCost() {
        // Example: $0.15 per km
        return mileage * 0.15;
    }

    private int yearDifference() {
        return java.time.Year.now().getValue() - year;
    }
}

// Bus class
class Bus extends Vehicle {
    private int seatingCapacity;

    public Bus(String vehicleId, String brand, String model, int year, double mileage, String fuelType, String currentStatus, int seatingCapacity) {
        super(vehicleId, brand, model, year, mileage, fuelType, currentStatus);
        this.seatingCapacity = seatingCapacity;
    }

    @Override
    public double getVehicleValue() {
        return 80000 - (yearDifference() * 4000);
    }

    @Override
    public double calculateRunningCost() {
        return mileage * 0.4;
    }

    private int yearDifference() {
        return java.time.Year.now().getValue() - year;
    }
}

// Truck class
class Truck extends Vehicle {
    private double loadCapacity; // in tons

    public Truck(String vehicleId, String brand, String model, int year, double mileage, String fuelType, String currentStatus, double loadCapacity) {
        super(vehicleId, brand, model, year, mileage, fuelType, currentStatus);
        this.loadCapacity = loadCapacity;
    }

    @Override
    public double getVehicleValue() {
        return 120000 - (yearDifference() * 6000);
    }

    @Override
    public double calculateRunningCost() {
        return mileage * 0.6;
    }

    private int yearDifference() {
        return java.time.Year.now().getValue() - year;
    }
}

// Driver class
class Driver {
    String driverId;
    String driverName;
    String licenseType;
    Vehicle assignedVehicle;
    int totalTrips;

    public Driver(String driverId, String driverName, String licenseType) {
        this.driverId = driverId;
        this.driverName = driverName;
        this.licenseType = licenseType;
        this.assignedVehicle = null;
        this.totalTrips = 0;
    }

    public void assignVehicle(Vehicle vehicle) {
        this.assignedVehicle = vehicle;
    }

    public void incrementTrips() {
        totalTrips++;
    }

    @Override
    public String toString() {
        return String.format("Driver [ID=%s, Name=%s, License=%s, Trips=%d, Assigned Vehicle=%s]",
                driverId, driverName, licenseType, totalTrips,
                assignedVehicle != null ? assignedVehicle.vehicleId : "None");
    }
}
