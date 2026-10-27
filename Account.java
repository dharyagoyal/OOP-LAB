// Base class for all accounts
abstract class BankAccount {
    protected String accountNumber;
    protected String name;

    // Constructor
    public BankAccount(String accountNumber, String name) {
        this.accountNumber = accountNumber;
        this.name = name;
    }

    // Abstract method to display unique details
    public abstract void displayDetails();
}

// Subclass for Savings Account
class SavingsAccount extends BankAccount {
    private double interestRate;

    // Constructor
    public SavingsAccount(String accountNumber, String name, double interestRate) {
        super(accountNumber, name);
        this.interestRate = interestRate;
    }

    @Override
    public void displayDetails() {
        System.out.println("--- Savings Account Details ---");
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Account Holder : " + name);
        System.out.println("Interest Rate  : " + interestRate + "%");
        System.out.println();
    }
}

// Subclass for Current Account
class CurrentAccount extends BankAccount {
    private double overdueLimit;

    // Constructor
    public CurrentAccount(String accountNumber, String name, double overdueLimit) {
        super(accountNumber, name);
        this.overdueLimit = overdueLimit;
    }

    @Override
    public void displayDetails() {
        System.out.println("--- Current Account Details ---");
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Account Holder : " + name);
        System.out.println("Overdue Limit  : $" + overdueLimit);
        System.out.println();
    }
}

// Public class matching the filename Account.java
public class Account {
    public static void main(String[] args) {
        // Creating a Savings Account
        SavingsAccount savings = new SavingsAccount("SAV12345", "Alice Smith", 4.5);

        // Creating a Current Account
        CurrentAccount current = new CurrentAccount("CUR67890", "Bob Jones", 5000.0);

        // Displaying details
        savings.displayDetails();
        current.displayDetails();
    }
}
