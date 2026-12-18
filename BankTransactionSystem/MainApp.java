import transaction.Account;
import reports.ReportGenerator;
import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Account Number: ");
        String accNumber = scanner.nextLine().trim();

        System.out.print("Enter Initial Balance: ");
        double initialBalance = scanner.nextDouble();

        Account account = new Account(accNumber, initialBalance);
        ReportGenerator reportGenerator = new ReportGenerator();

        int choice;
        do {
            System.out.println("\n--- Bank Transaction Menu ---");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Generate Transaction Report");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter deposit amount: ");
                    double depositAmount = scanner.nextDouble();
                    account.deposit(depositAmount);
                    break;
                case 2:
                    System.out.print("Enter withdrawal amount: ");
                    double withdrawAmount = scanner.nextDouble();
                    account.withdraw(withdrawAmount);
                    break;
                case 3:
                    System.out.printf("Current Balance: %.2f%n", account.getBalance());
                    break;
                case 4:
                    reportGenerator.generateReport(account);
                    break;
                case 5:
                    System.out.println("Exiting application. Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 5);

        scanner.close();
    }
}
