import java.time.Year;

public class Car {
    // Instance variables (attributes)
    private String brand;
    private String model;
    private int year;
    private String color;
    private boolean isRunning;

    // Constructor that initializes all attributes
    public Car(String brand, String model, int year, String color) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.color = color;
        this.isRunning = false; // Cars are off by default
    }

    // Method to start the engine
    public void startEngine() {
        if (!isRunning) {
            isRunning = true;
            System.out.println(brand + " " + model + " engine started.");
        } else {
            System.out.println(brand + " " + model + " is already running.");
        }
    }

    // Method to stop the engine
    public void stopEngine() {
        if (isRunning) {
            isRunning = false;
            System.out.println(brand + " " + model + " engine stopped.");
        } else {
            System.out.println(brand + " " + model + " is already stopped.");
        }
    }

    // Method to display car information
    public void displayInfo() {
        System.out.println("Car Info:");
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
        System.out.println("Color: " + color);
        System.out.println("Running: " + (isRunning ? "Yes" : "No"));
        System.out.println("--------------------------");
    }

    // Method to calculate car age
    public int getAge() {
        int currentYear = Year.now().getValue();
        return currentYear - year;
    }

    public static void main(String[] args) {
        // Create 3 different Car objects
        Car car1 = new Car("Toyota", "Camry", 2015, "Red");
        Car car2 = new Car("Honda", "Civic", 2020, "Blue");
        Car car3 = new Car("Ford", "Mustang", 2023, "Black");

        // Call methods on each object to show behavior and state
        car1.displayInfo();
        car1.startEngine();
        car1.displayInfo();
        System.out.println("Car1 age: " + car1.getAge() + " years\n");

        car2.displayInfo();
        car2.startEngine();
        car2.stopEngine();
        System.out.println("Car2 age: " + car2.getAge() + " years\n");

        car3.displayInfo();
        car3.startEngine();
        car3.stopEngine();
        System.out.println("Car3 age: " + car3.getAge() + " years\n");

        /*
         * Real-world analogy:
         * - Each Car object represents a real, individual car.
         * - Even though they all belong to the same "Car" class (like a blueprint),
         *   each car has its own brand, model, color, and state (whether it's running or not).
         * - Like real cars, one car starting or stopping doesn’t affect the others.
         * - The Car class defines the structure and behavior, while objects are real instances.
         */
    }
}
