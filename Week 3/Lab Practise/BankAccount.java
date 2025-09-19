public class BankAccount {
    // Private instance variables
    private String accountNumber;
    private String accountHolderName;
    private double balance;

    // Static variables
    private static int totalAccounts = 0;
    private static int accountCounter = 1;

    // Constructor
    public BankAccount(String accountHolderName, double initialDeposit) {
        if (initialDeposit < 0) {
            System.out.println("Initial deposit cannot be negative. Setting to 0.");
            initialDeposit = 0;
        }
        this.accountHolderName = accountHolderName;
        this.balance = initialDeposit;
        this.accountNumber = generateAccountNumber();
        totalAccounts++;
    }

    // Static method to generate unique account numbers
    public static String generateAccountNumber() {
        return "ACC" + String.format("%03d", accountCounter++);
    }

    // Static method to get total number of accounts
    public static int getTotalAccounts() {
        return totalAccounts;
    }

    // Instance method to deposit money
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be positive.");
            return;
        }
        balance += amount;
        System.out.println("Deposited $" + amount + " into account " + accountNumber);
    }

    // Instance method to withdraw money
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
        } else if (amount > balance) {
            System.out.println("Insufficient funds in account " + accountNumber);
        } else {
            balance -= amount;
            System.out.println("Withdrew $" + amount + " from account " + accountNumber);
        }
    }

    // Instance method to check balance
    public double checkBalance() {
        return balance;
    }

    // Display account info
    public void displayAccountInfo() {
        System.out.println("==================================");
        System.out.println("Account Number:   " + accountNumber);
        System.out.println("Account Holder:   " + accountHolderName);
        System.out.println("Current Balance:  $" + balance);
        System.out.println("==================================");
    }

    // Main method to demonstrate functionality
    public static void main(String[] args) {
        // Create a fixed-size array of BankAccount objects
        BankAccount[] accounts = new BankAccount[3];

        // Create bank accounts
        accounts[0] = new BankAccount("Alice", 500);
        accounts[1] = new BankAccount("Bob", 1000);
        accounts[2] = new BankAccount("Charlie", 750);

        // Perform transactions
        accounts[0].deposit(200);
        accounts[1].withdraw(300);
        accounts[2].withdraw(1000); // should show insufficient funds
        accounts[2].deposit(-50);   // should show invalid deposit

        // Display account details
        for (int i = 0; i < accounts.length; i++) {
            accounts[i].displayAccountInfo();
        }

        // Show total number of accounts created (static method)
        System.out.println("Total Bank Accounts Created: " + BankAccount.getTotalAccounts());

        /*
         * 🔍 Explanation:
         * - Each account has its own instance variables (holder name, balance, account number).
         * - Static variables like totalAccounts and accountCounter are shared across all accounts.
         * - generateAccountNumber() uses a static counter to ensure unique IDs like ACC001, ACC002...
         * - No collection classes used, only basic array.
         */
    }
}
