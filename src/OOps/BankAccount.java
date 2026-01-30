package OOps;

public class BankAccount {
    // STATIC VARIABLES (Shared by ALL accounts)
    public static String bankName = "ABC Bank";      // Bank name is same for all
    public static int totalAccounts = 0;             // Count of all accounts
    public static double interestRate = 3.5;         // Same interest for all

    // INSTANCE VARIABLES (Individual to EACH account)
    public String accountHolder;                      // Each person has own name
    public int accountNumber;                         // Each person has own number
    public double balance;                            // Each person has own balance

    // CONSTRUCTOR - Runs when new account is created
    public BankAccount(String name, int accNum, double initialBalance) {
        this.accountHolder = name;
        this.accountNumber = accNum;
        this.balance = initialBalance;
        totalAccounts++;  // Increment shared counter

        System.out.println("✅ Account created for: " + name);
        System.out.println("   Total accounts in bank: " + totalAccounts);
    }

    // INSTANCE METHOD - Works with individual account data
    public void deposit(double amount) {
        balance = balance + amount;  // Updates THIS account's balance
        System.out.println(accountHolder + " deposited $" + amount);
        System.out.println("New balance: $" + balance);
    }

    // INSTANCE METHOD - Works with individual account data
    public void withdraw(double amount) {
        if (balance >= amount) {
            balance = balance - amount;
            System.out.println(accountHolder + " withdrew $" + amount);
            System.out.println("New balance: $" + balance);
        } else {
            System.out.println("❌ Insufficient balance!");
        }
    }

    // STATIC METHOD - Works with shared data only
    public static void changeBankName(String newName) {
        bankName = newName;  // Changes for everyone
        System.out.println("🏦 Bank name changed to: " + bankName);
    }

    // STATIC METHOD - Works with shared data only
    public static void changeInterestRate(double newRate) {
        interestRate = newRate;  // Changes for everyone
        System.out.println("📊 Interest rate changed to: " + interestRate + "%");
    }

    // INSTANCE METHOD - Uses both static and instance data
    public void displayInfo() {
        System.out.println("\n═══════════════════════════════");
        System.out.println("🏦 Bank: " + bankName);           // Static
        System.out.println("👤 Account Holder: " + accountHolder);  // Instance
        System.out.println("🔢 Account Number: " + accountNumber);  // Instance
        System.out.println("💰 Balance: $" + balance);              // Instance
        System.out.println("📊 Interest Rate: " + interestRate + "%"); // Static
        System.out.println("═══════════════════════════════");
    }

    // STATIC METHOD - Display bank statistics
    public static void displayBankStats() {
        System.out.println("\n📈 BANK STATISTICS");
        System.out.println("Bank Name: " + bankName);
        System.out.println("Total Accounts: " + totalAccounts);
        System.out.println("Interest Rate: " + interestRate + "%");
    }
}
