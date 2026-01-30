package OOps;

// MAIN CLASS - Test the system
public class BankSystem {
    public static void main(String[] args) {
        System.out.println("🏦 WELCOME TO ABC BANK SYSTEM\n");

        // Creating three bank accounts
        BankAccount acc1 = new BankAccount("Alice", 1001, 5000.0);
        BankAccount acc2 = new BankAccount("Bob", 1002, 3000.0);
        BankAccount acc3 = new BankAccount("Charlie", 1003, 7000.0);

        System.out.println("\n" + "=".repeat(50));

        // Display all account information
        acc1.displayInfo();
        acc2.displayInfo();
        acc3.displayInfo();

        // Perform transactions
        System.out.println("\n💳 PERFORMING TRANSACTIONS\n");
        acc1.deposit(1000);
        acc2.withdraw(500);
        acc3.deposit(2000);

        // Change bank-wide settings (static data)
        System.out.println("\n🔧 CHANGING BANK SETTINGS\n");
        BankAccount.changeInterestRate(4.0);
        BankAccount.changeBankName("XYZ Bank");

        // Display updated information
        System.out.println("\n📋 UPDATED ACCOUNT INFORMATION");
        acc1.displayInfo();
        acc2.displayInfo();
        acc3.displayInfo();

        // Display bank statistics
        BankAccount.displayBankStats();
    }
}