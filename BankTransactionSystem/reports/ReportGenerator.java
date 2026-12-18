package reports;

import transaction.Account;
import java.util.List;

public class ReportGenerator {
    public void generateReport(Account account) {
        System.out.println("\n========================================");
        System.out.println("          TRANSACTION REPORT            ");
        System.out.println("========================================");
        System.out.println("Account Number : " + account.getAccountNumber());
        System.out.printf("Current Balance: %.2f%n", account.getBalance());
        System.out.println("----------------------------------------");
        System.out.println("Transaction History:");

        List<String> history = account.getTransactionHistory();
        if (history.isEmpty()) {
            System.out.println("  No transactions recorded.");
        } else {
            for (int i = 0; i < history.size(); i++) {
                System.out.printf("  %d. %s%n", i + 1, history.get(i));
            }
        }
        System.out.println("========================================\n");
    }
}
