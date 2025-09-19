// Base class
public class Vehicle {
    // 🔒 Protected instance variables (accessible to subclasses)
    protected String make;
    protected String model;
    protected int year;
    protected double fuelLevel;

    // ✅ Constructor
    public Vehicle(String make, String model, int year, double fuelLevel) {
        this.make = make;
        this.model = model;
        this.year = year;
        this.fuelLevel = fuelLevel;
    }

    // ✅ Common methods for all vehicles
    public void startVehicle() {
        System.out.println(make + " " + model + " is starting...");
    }

    public void stopVehicle() {
        System.out.println(make + " " + model + " is stopping...");
    }

    public void refuel(double amount) {
        fuelLevel += amount;
        System.out.println(make + " " + model + " refueled with " + amount + " liters.");
    }

    public void displayVehicleInfo() {
        System.out.println("Vehicle: " + make + " " + model + " (" + year + ")");
        System.out.println("Fuel Level: " + fuelLevel + " liters");
    }

    // ✅ Main method to demonstrate OOP concepts
    public static void main(String[] args) {
        // 🔧 Create different types of vehicles
        Vehicle car = new Car("Toyota", "Camry", 2020, 50.0, 4);
        Vehicle truck = new Truck("Ford", "F-150", 2019, 70.0, 1000);
        Vehicle motorcycle = new Motorcycle("Harley-Davidson", "Street 750", 2021, 15.0, false);

        // 🔁 Reusability: Using the same Vehicle base class for all types
        Vehicle[] vehicles = { car, truck, motorcycle };

        // 🔁 Polymorphic behavior: same method called, different result depending on object type
        for (Vehicle v : vehicles) {
            v.startVehicle();
            v.refuel(10);
            v.displayVehicleInfo();
            v.stopVehicle();
            System.out.println("-------------------------");
        }

        /*
         * 💬 Explanation:
         * 
         * 🔄 How does this show reusability?
         * - The Vehicle class defines shared functionality (start, stop, refuel).
         * - Car, Truck, and Motorcycle inherit from it and reuse this code.
         * 
         * ➕ How could this be extended for new vehicle types?
         * - Simply create a new subclass (e.g., Bus or EVCar) that extends Vehicle.
         * - Override or extend functionality as needed.
         * 
         * ✅ Benefits over writing separate classes:
         * - Avoids duplication of shared code (DRY principle).
         * - Makes maintenance easier (fix in one place).
         * - Enables polymorphism, making the system more flexible and extensible.
         */
    }
}

// 🔽 Subclass: Car
class Car extends Vehicle {
    private int numberOfDoors;

    public Car(String make, String model, int year, double fuelLevel, int numberOfDoors) {
        super(make, model, year, fuelLevel);
        this.numberOfDoors = numberOfDoors;
    }

    @Override
    public void displayVehicleInfo() {
        super.displayVehicleInfo();
        System.out.println("Type: Car");
        System.out.println("Doors: " + numberOfDoors);
    }
}

// 🔽 Subclass: Truck
class Truck extends Vehicle {
    private double payloadCapacity;

    public Truck(String make, String model, int year, double fuelLevel, double payloadCapacity) {
        super(make, model, year, fuelLevel);
        this.payloadCapacity = payloadCapacity;
    }

    @Override
    public void displayVehicleInfo() {
        super.displayVehicleInfo();
        System.out.println("Type: Truck");
        System.out.println("Payload Capacity: " + payloadCapacity + " kg");
    }
}

// 🔽 Subclass: Motorcycle
class Motorcycle extends Vehicle {
    private boolean hasSidecar;

    public Motorcycle(String make, String model, int year, double fuelLevel, boolean hasSidecar) {
        super(make, model, year, fuelLevel);
        this.hasSidecar = hasSidecar;
    }

    @Override
    public void displayVehicleInfo() {
        super.displayVehicleInfo();
        System.out.println("Type: Motorcycle");
        System.out.println("Has Sidecar: " + (hasSidecar ? "Yes" : "No"));
    }
}
