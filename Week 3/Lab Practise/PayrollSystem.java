public class PayrollSystem {
    public static void main(String[] args) {
        // Create different types of employees
        Employee emp1 = new Employee("Alice", "HR", 50000, "full-time", 5000); // bonus
        Employee emp2 = new Employee("Bob", "Sales", 200, "part-time", 80);    // hourlyRate, hours
        Employee emp3 = new Employee("Charlie", "IT", 60000, "contract");      // fixed

        // Generate payslips
        emp1.generatePaySlip();
        emp2.generatePaySlip();
        emp3.generatePaySlip();

        // Display all employee info
        emp1.displayEmployeeInfo();
        emp2.displayEmployeeInfo();
        emp3.displayEmployeeInfo();

        // Show total employees
        System.out.println("Total Employees: " + Employee.getTotalEmployees());
    }
}

// =======================
// 👤 Employee Class
// =======================
class Employee {
    private String empId;
    private String empName;
    private String department;
    private double baseSalary;
    private String empType;

    private static int empCounter = 1;
    private static int totalEmployees = 0;

    private double calculatedSalary;
    private double calculatedTax;

    // Full-time constructor (base + bonus)
    public Employee(String empName, String department, double baseSalary, String empType, double bonus) {
        this.empId = generateEmpId();
        this.empName = empName;
        this.department = department;
        this.baseSalary = baseSalary;
        this.empType = empType;
        totalEmployees++;

        calculateSalary(bonus); // method overloading
        calculateTax();         // method overloading
    }

    // Part-time constructor (hourly rate, hours worked)
    public Employee(String empName, String department, double hourlyRate, String empType, int hoursWorked) {
        this.empId = generateEmpId();
        this.empName = empName;
        this.department = department;
        this.empType = empType;
        totalEmployees++;

        calculateSalary(hourlyRate, hoursWorked); // overload
        calculateTax();                           // overload
    }

    // Contract constructor (fixed salary)
    public Employee(String empName, String department, double fixedAmount, String empType) {
        this.empId = generateEmpId();
        this.empName = empName;
        this.department = department;
        this.empType = empType;
        totalEmployees++;

        calculateSalary(); // overload
        calculateTax();    // overload
    }

    // ========== Static ID Generator ==========
    private String generateEmpId() {
        return "EMP" + String.format("%03d", empCounter++);
    }

    public static int getTotalEmployees() {
        return totalEmployees;
    }

    // ========== Overloaded calculateSalary() ==========
    public void calculateSalary(double bonus) {
        this.calculatedSalary = this.baseSalary + bonus;
    }

    public void calculateSalary(double hourlyRate, int hoursWorked) {
        this.calculatedSalary = hourlyRate * hoursWorked;
    }

    public void calculateSalary() {
        this.calculatedSalary = this.baseSalary;
    }

    // ========== Overloaded calculateTax() ==========
    public void calculateTax() {
        switch (empType.toLowerCase()) {
            case "full-time":
                calculatedTax = calculatedSalary * 0.20;
                break;
            case "part-time":
                calculatedTax = calculatedSalary * 0.10;
                break;
            case "contract":
                calculatedTax = calculatedSalary * 0.15;
                break;
            default:
                calculatedTax = 0;
        }
    }

    // ========== Display Methods ==========
    public void generatePaySlip() {
        System.out.println("============== PAY SLIP ==============");
        System.out.println("Employee ID:     " + empId);
        System.out.println("Name:            " + empName);
        System.out.println("Department:      " + department);
        System.out.println("Employee Type:   " + empType);
        System.out.printf("Salary:          $%.2f\n", calculatedSalary);
        System.out.printf("Tax Deducted:    $%.2f\n", calculatedTax);
        System.out.printf("Net Pay:         $%.2f\n", (calculatedSalary - calculatedTax));
        System.out.println("=======================================\n");
    }

    public void displayEmployeeInfo() {
        System.out.println("Employee ID: " + empId +
                " | Name: " + empName +
                " | Department: " + department +
                " | Type: " + empType +
                " | Net Salary: $" + String.format("%.2f", calculatedSalary - calculatedTax));
    }
}

