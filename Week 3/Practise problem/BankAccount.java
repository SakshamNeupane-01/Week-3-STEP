public class BankAccount {
    // 🔁 Static variables (shared by all instances)
    private static String bankName;
    private static int totalAccounts = 0;
    private static double interestRate;

    // 🔁 Instance variables (unique per object)
    private String accountNumber;
    private String accountHolder;
    private double balance;

    // ✅ Constructor to initialize instance variables and increment totalAccounts
    public BankAccount(String accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
        totalAccounts++;  // Increment when a new account is created
    }

    // ✅ Static methods (shared functionality)
    public static void setBankName(String name) {
        bankName = name;
    }

    public static void setInterestRate(double rate) {
        interestRate = rate;
    }

    public static int getTotalAccounts() {
        return totalAccounts;
    }

    public static void displayBankInfo() {
        System.out.println("Bank Name: " + bankName);
        System.out.println("Total Accounts: " + totalAccounts);
        System.out.println("Interest Rate: " + interestRate + "%");
        System.out.println("----------------------------------");
    }

    // ✅ Instance methods (specific to each account)
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println(accountHolder + " deposited $" + amount);
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println(accountHolder + " withdrew $" + amount);
        } else {
            System.out.println("Insufficient funds for " + accountHolder);
        }
    }

    public double calculateInterest() {
        return balance * (interestRate / 100);
    }

    public void displayAccountInfo() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: $" + balance);
        System.out.println("Calculated Interest: $" + calculateInterest());
        System.out.println("----------------------------------");
    }

    // ✅ Main method to demonstrate static vs instance members
    public static void main(String[] args) {
        // 🔹 Set static members (bank-wide settings)
        BankAccount.setBankName("OpenAI Federal Bank");
        BankAccount.setInterestRate(5.0);

        // 🔹 Create individual bank accounts (instance members)
        BankAccount acc1 = new BankAccount("001", "Alice", 1000);
        BankAccount acc2 = new BankAccount("002", "Bob", 2000);
        BankAccount acc3 = new BankAccount("003", "Charlie", 1500);

        // 🔹 Call static method using class name (preferred)
        BankAccount.displayBankInfo();

        // 🔹 Call static method using object (allowed, but not recommended)
        acc1.displayBankInfo();  // Still refers to the same static data

        // 🔹 Perform operations on individual accounts (instance methods)
        acc1.deposit(500);
        acc2.withdraw(300);
        acc3.deposit(200);

        // 🔹 Display info for each account (show unique instance data)
        acc1.displayAccountInfo();
        acc2.displayAccountInfo();
        acc3.displayAccountInfo();

        // 🔹 Show total accounts using static method
        System.out.println("Total Bank Accounts Created: " + BankAccount.getTotalAccounts());

        /*
         * 🔍 Summary:
         * - Static members (like bank name and interest rate) are shared across all accounts.
         * - Changing static variables affects all instances.
         * - Instance members (like balance, account holder) are unique to each object.
         * - Static methods can be called without creating an object.
         * - Instance methods require an object to be called.
         */
    }
}
