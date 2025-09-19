import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

public class EmployeePayrollSystem {
    public static void main(String[] args) throws ParseException {
        // Set company-wide details
        Employee.setCompanyName("Tech Solutions Inc.");
        Employee.setWorkingDaysPerMonth(30);

        // Create some employees
        FullTimeEmployee emp1 = new FullTimeEmployee("E001", "Alice", "IT", "Developer", 6000, "2022-01-15");
        PartTimeEmployee emp2 = new PartTimeEmployee("E002", "Bob", "IT", "Support", 20, "2023-02-10"); // hourly wage
        ContractEmployee emp3 = new ContractEmployee("E003", "Charlie", "HR", "Recruiter", 3000, "2023-01-01", 6); // fixed contract

        Employee[] employees = {emp1, emp2, emp3};

        // Create departments
        Department itDept = new Department("D01", "IT", emp1, 50000);
        Department hrDept = new Department("D02", "HR", emp3, 30000);
        itDept.addEmployee(emp1);
        itDept.addEmployee(emp2);
        hrDept.addEmployee(emp3);

        // Mark attendance for employees (present = true, absent = false)
        for (int day = 1; day <= 30; day++) {
            emp1.markAttendance(day, true);
            emp2.markAttendance(day, day % 2 == 0); // works every alternate day
            emp3.markAttendance(day, true);
        }

        // Request some leaves
        emp1.requestLeave(2);
        emp2.requestLeave(1);
        emp3.requestLeave(0);

        // Generate payslips
        for (Employee e : employees) {
            e.generatePaySlip();
            System.out.println("-------------------------");
        }

        // Company payroll report
        System.out.printf("Total company payroll: $%.2f\n", Employee.calculateCompanyPayroll(employees));

        // Department wise expenses
        Map<String, Double> deptExpenses = Department.getDepartmentWiseExpenses(new Department[]{itDept, hrDept});
        System.out.println("Department-wise Salary Expenses:");
        deptExpenses.forEach((k, v) -> System.out.printf("%s: $%.2f\n", k, v));

        // Attendance report
        Employee.getAttendanceReport(employees);
    }
}

// Abstract Employee class
abstract class Employee {
    protected String empId;
    protected String empName;
    protected String department;
    protected String designation;
    protected double baseSalary;
    protected String joinDate;
    protected boolean[] attendanceRecord; // 30 days attendance
    protected int leaveDaysTaken;

    protected static int totalEmployees = 0;
    protected static String companyName;
    protected static double totalSalaryExpense = 0;
    protected static int workingDaysPerMonth;

    public Employee(String empId, String empName, String department, String designation,
                    double baseSalary, String joinDate) {
        this.empId = empId;
        this.empName = empName;
        this.department = department;
        this.designation = designation;
        this.baseSalary = baseSalary;
        this.joinDate = joinDate;
        this.attendanceRecord = new boolean[30];
        this.leaveDaysTaken = 0;
        totalEmployees++;
    }

    public static void setCompanyName(String name) {
        companyName = name;
    }

    public static void setWorkingDaysPerMonth(int days) {
        workingDaysPerMonth = days;
    }

    public void markAttendance(int day, boolean present) {
        if (day < 1 || day > 30) {
            System.out.println("Invalid day for attendance");
            return;
        }
        attendanceRecord[day - 1] = present;
    }

    public abstract double calculateSalary();

    // Bonus: 5% of base salary for full-time, 2% for part-time, none for contract
    public double calculateBonus() {
        if (this instanceof FullTimeEmployee) {
            return baseSalary * 0.05;
        } else if (this instanceof PartTimeEmployee) {
            return baseSalary * 0.02;
        } else {
            return 0;
        }
    }

    public void generatePaySlip() {
        double salary = calculateSalary();
        double bonus = calculateBonus();
        double totalPay = salary + bonus;
        totalSalaryExpense += totalPay;

        System.out.println("PaySlip for " + empName + " (" + empId + ")");
        System.out.println("Department: " + department + ", Designation: " + designation);
        System.out.printf("Base Salary/Pay: $%.2f\n", salary);
        System.out.printf("Bonus: $%.2f\n", bonus);
        System.out.printf("Total Pay: $%.2f\n", totalPay);
        System.out.println("Attendance: " + countPresentDays() + " days present, Leave taken: " + leaveDaysTaken);
    }

    public int countPresentDays() {
        int count = 0;
        for (boolean present : attendanceRecord) {
            if (present) count++;
        }
        return count;
    }

    public void requestLeave(int days) {
        if (days < 0) {
            System.out.println("Invalid leave days");
            return;
        }
        leaveDaysTaken += days;
        System.out.println(empName + " requested " + days + " leave days.");
    }

    public static double calculateCompanyPayroll(Employee[] employees) {
        double total = 0;
        for (Employee e : employees) {
            total += e.calculateSalary() + e.calculateBonus();
        }
        return total;
    }

    public static void getAttendanceReport(Employee[] employees) {
        System.out.println("\n--- Attendance Report ---");
        for (Employee e : employees) {
            System.out.println(e.empName + ": Present " + e.countPresentDays() + " days, Leave taken: " + e.leaveDaysTaken);
        }
    }
}

// Full-time employee
class FullTimeEmployee extends Employee {
    public FullTimeEmployee(String empId, String empName, String department, String designation,
                            double baseSalary, String joinDate) {
        super(empId, empName, department, designation, baseSalary, joinDate);
    }

    @Override
    public double calculateSalary() {
        // Full salary if attendance >= working days - leave days, else proportional
        int present = countPresentDays();
        int payableDays = present - leaveDaysTaken;
        payableDays = Math.max(payableDays, 0);
        return (baseSalary / workingDaysPerMonth) * payableDays;
    }
}

// Part-time employee (paid hourly)
class PartTimeEmployee extends Employee {
    private double hourlyWage;

    public PartTimeEmployee(String empId, String empName, String department, String designation,
                           double hourlyWage, String joinDate) {
        super(empId, empName, department, designation, 0, joinDate);
        this.hourlyWage = hourlyWage;
    }

    @Override
    public double calculateSalary() {
        // Let's say 8 working hours per present day
        int present = countPresentDays();
        int payableDays = present - leaveDaysTaken;
        payableDays = Math.max(payableDays, 0);
        return payableDays * 8 * hourlyWage;
    }
}

// Contract employee (fixed salary for contract period)
class ContractEmployee extends Employee {
    private int contractMonths;

    public ContractEmployee(String empId, String empName, String department, String designation,
                            double baseSalary, String joinDate, int contractMonths) {
        super(empId, empName, department, designation, baseSalary, joinDate);
        this.contractMonths = contractMonths;
    }

    @Override
    public double calculateSalary() {
        // Fixed monthly salary regardless of attendance
        return baseSalary;
    }
}

// Department class
class Department {
    private String deptId;
    private String deptName;
    private Employee manager;
    private Employee[] employees;
    private int employeeCount;
    private double budget;

    public Department(String deptId, String deptName, Employee manager, double budget) {
        this.deptId = deptId;
        this.deptName = deptName;
        this.manager = manager;
        this.budget = budget;
        this.employees = new Employee[50];
        this.employeeCount = 0;
    }

    public void addEmployee(Employee employee) {
        if (employeeCount < employees.length) {
            employees[employeeCount++] = employee;
        }
    }

    public String getDeptName() { return deptName; }

    public double calculateTotalExpenses() {
        double total = 0;
        for (int i = 0; i < employeeCount; i++) {
            total += employees[i].calculateSalary() + employees[i].calculateBonus();
        }
        return total;
    }

    public static Map<String, Double> getDepartmentWiseExpenses(Department[] departments) {
        Map<String, Double> map = new HashMap<>();
        for (Department d : departments) {
            map.put(d.getDeptName(), d.calculateTotalExpenses());
        }
        return map;
    }
}
