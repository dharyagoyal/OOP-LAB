import java.util.Scanner;

public class StudentEmailOperations {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Accepting the student's email address (using nextLine to preserve
        // leading/trailing spaces for step 9)
        System.out.print("Enter the student's email address: ");
        String rawEmail = scanner.nextLine();

        // 9. Remove leading or trailing spaces using trim()
        // (Trimming early so subsequent checks work cleanly, while displaying raw vs
        // trimmed)
        String trimmedEmail = rawEmail.trim();
        System.out.println("\n--- String Operations Results ---");
        System.out.println("9. Trimmed Email: '" + trimmedEmail + "'");

        // 1. Determine and display the length of the email address
        int length = trimmedEmail.length();
        System.out.println("1. Length of the email address: " + length);

        // Basic validation to ensure '@' exists before extracting username and domain
        int atIndex = trimmedEmail.indexOf('@');
        if (atIndex > 0 && atIndex < trimmedEmail.length() - 1) {

            // 2. Extract and display the username (before @)
            String username = trimmedEmail.substring(0, atIndex);
            System.out.println("2. Extracted Username: " + username);

            // 3. Extract and display the domain name (after @) and verify with
            // "bmsce.ac.in"
            String domain = trimmedEmail.substring(atIndex + 1);
            System.out.println("3. Extracted Domain: " + domain);

            if (domain.equalsIgnoreCase("bmsce.ac.in")) {
                System.out.println(" -> Verification: Valid BMSCE institutional email.");
            } else {
                System.out.println(" -> Verification: Does NOT belong to bmsce.ac.in.");
            }
        } else {
            System.out.println("2 & 3. Invalid email format (missing or misplaced '@' symbol).");
        }

        // 4. Convert the complete email address to lowercase
        String lowerCaseEmail = trimmedEmail.toLowerCase();
        System.out.println("4. Lowercase Email: " + lowerCaseEmail);

        // 5. Check whether the email starts with a given prefix
        System.out.print("\nEnter a prefix to check (e.g., USN/registration number): ");
        String prefix = scanner.nextLine();
        if (lowerCaseEmail.startsWith(prefix.toLowerCase())) {
            System.out.println("5. Prefix Check: The email starts with '" + prefix + "'.");
        } else {
            System.out.println("5. Prefix Check: The email does NOT start with '" + prefix + "'.");
        }

        // 6. Check whether the email ends with "bmsce.ac.in"
        boolean endsWithDomain = lowerCaseEmail.endsWith("bmsce.ac.in");
        System.out.println("6. Ends with 'bmsce.ac.in': " + endsWithDomain);

        // 7. Replace "bmsce.ac.in" with "cse.bmsce.ac.in"
        String updatedEmail = lowerCaseEmail.replace("bmsce.ac.in", "cse.bmsce.ac.in");
        System.out.println("7. Updated Email (Domain Replaced): " + updatedEmail);

        // 8. Check whether the email contains a specific character or sequence
        System.out.print("\nEnter a character or sequence to search for (e.g., 'cse' or '2025'): ");
        String sequence = scanner.nextLine();
        boolean containsSeq = lowerCaseEmail.contains(sequence.toLowerCase());
        System.out.println("8. Contains '" + sequence + "': " + containsSeq);

        // 10. Compare two email addresses ignoring case differences
        System.out.print("\nEnter a second email address to compare: ");
        String secondEmail = scanner.nextLine().trim();
        if (trimmedEmail.equalsIgnoreCase(secondEmail)) {
            System.out.println("10. Comparison Result: Both email addresses are identical (ignoring case).");
        } else {
            System.out.println("10. Comparison Result: The two email addresses are different.");
        }

        scanner.close();
    }
}