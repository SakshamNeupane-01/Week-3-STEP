public class PersonalFinanceManagement {
    public static void main(String[] args) {
        // Set bank name (static, shared across all accounts)
        PersonalAccount.setBankName("Global Trust Bank");

        // Create 3 personal accounts
        PersonalAccount acc1 = new PersonalAccount("Alice Johnson");
        PersonalAccount acc2 = new PersonalAccount("Bob Smith");
        PersonalAccount acc3 = new PersonalAccount("Charlie Davis");

        // Perform transactions for acc1
        acc1.addIncome(5000, "Salary");
        acc1.addExpense(1500, "Rent");
        acc1.addExpense(200, "Groceries");

        // Perform transactions for acc2
        acc2.addIncome(7000, "Freelance Project");
        acc2.addExpense(1000, "Car Payment");
        acc2.addExpense(300, "Utilities");

        // Perform transactions for acc3
        acc3.addIncome(4500, "Consulting");
        acc3.addExpense(500, "Entertainment");
        acc3.addExpense(100, "Transport");

        // Display summaries
        System.out.println("Bank Name (shared): " + PersonalAccount.getBankName());
        System.out.println("Total Accounts Created: " + PersonalAccount.getTotalAccounts());
        System.out.println();

        acc1.displayAccountSummary();
        System.out.println();
        acc2.displayAccountSummary();
        System.out.println();
        acc3.displayAccountSummary();
        System.out.println();

        // Demonstrate static vs instance variables:
        System.out.println("Changing bank name to 'International Bank'...");
        PersonalAccount.setBankName("International Bank");

        System.out.println("Bank Name from acc1: " + acc1.getBankName());
        System.out.println("Bank Name from acc2: " + acc2.getBankName());
        System.out.println("Bank Name from acc3: " + acc3.getBankName());

        System.out.println("Current balance for acc1: " + acc1.getCurrentBalance());
        System.out.println("Current balance for acc2: " + acc2.getCurrentBalance());
        System.out.println("Current balance for acc3: " + acc3.getCurrentBalance());
    }
}

class PersonalAccount {
    private String accountHolderName;
    private String accountNumber;
    private double currentBalance;
    private double totalIncome;
    private double totalExpenses;

    private static int totalAccounts = 0;
    private static String bankName = "Default Bank";

    // Constructor
    public PersonalAccount(String accountHolderName) {
        this.accountHolderName = accountHolderName;
        this.accountNumber = generateAccountNumber();
        this.currentBalance = 0;
        this.totalIncome = 0;
        this.totalExpenses = 0;
        totalAccounts++;
    }

    // Instance methods
    public void addIncome(double amount, String description) {
        if (amount <= 0) {
            System.out.println("Income amount must be positive.");
            return;
        }
        totalIncome += amount;
        currentBalance += amount;
        System.out.println(description + " income added: $" + amount);
    }

    public void addExpense(double amount, String description) {
        if (amount <= 0) {
            System.out.println("Expense amount must be positive.");
            return;
        }
        if (amount > currentBalance) {
            System.out.println("Insufficient balance for expense: " + description);
            return;
        }
        totalExpenses += amount;
        currentBalance -= amount;
        System.out.println(description + " expense deducted: $" + amount);
    }

    public double calculateSavings() {
        return totalIncome - totalExpenses;
    }

    public void displayAccountSummary() {
        System.out.println("Account Summary for " + accountHolderName + " (Account #: " + accountNumber + ")");
        System.out.println("Current Balance: $" + currentBalance);
        System.out.println("Total Income: $" + totalIncome);
        System.out.println("Total Expenses: $" + totalExpenses);
        System.out.println("Savings: $" + calculateSavings());
        System.out.println("Bank Name: " + bankName);
    }

    // Static methods
    public static void setBankName(String name) {
        bankName = name;
    }

    public static String getBankName() {
        return bankName;
    }

    public static int getTotalAccounts() {
        return totalAccounts;
    }

    public static String generateAccountNumber() {
        return "ACC" + String.format("%03d", totalAccounts + 1);
    }

    // Getter for current balance (demonstrate instance variable)
    public double getCurrentBalance() {
        return currentBalance;
    }
}

