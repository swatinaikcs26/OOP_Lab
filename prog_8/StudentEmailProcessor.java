import java.util.Scanner;

public class StudentEmailProcessor {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        
        System.out.print("Enter the student's email address: ");
        String rawEmail = scanner.nextLine();

        String trimmedEmail = rawEmail.trim();
        System.out.println("\n--- String Operations Results ---");
        System.out.println("Trimmed Email: \"" + trimmedEmail + "\"");

        int length = trimmedEmail.length();
        System.out.println("Length of Email: " + length);

        int atIndex = trimmedEmail.indexOf('@');
        if (atIndex > 0 && atIndex < trimmedEmail.length() - 1) {
            String username = trimmedEmail.substring(0, atIndex);
            System.out.println("Username: " + username);

            String domain = trimmedEmail.substring(atIndex + 1);
            System.out.println("Domain Name: " + domain);

            if (domain.equalsIgnoreCase("bmsce.ac.in")) {
                System.out.println("Institution Verification: Valid BMSCE email address.");
            } else {
                System.out.println("Institution Verification: Does NOT belong to bmsce.ac.in.");
            }
        } else {
            System.out.println("Invalid email format: Missing or misplaced '@' symbol.");
        }

        String lowerCaseEmail = trimmedEmail.toLowerCase();
        System.out.println("Lowercase Email: " + lowerCaseEmail);

        System.out.print("\nEnter a prefix to check (e.g., registration number): ");
        String prefix = scanner.nextLine();
        if (trimmedEmail.startsWith(prefix)) {
            System.out.println("Prefix Check: Yes, the email starts with \"" + prefix + "\".");
        } else {
            System.out.println("Prefix Check: No, the email does not start with \"" + prefix + "\".");
        }

        boolean endsWithDomain = lowerCaseEmail.endsWith("bmsce.ac.in");
        System.out.println("Ends with 'bmsce.ac.in': " + endsWithDomain);

        String updatedEmail = lowerCaseEmail.replace("bmsce.ac.in", "cse.bmsce.ac.in");
        System.out.println("Updated Department Email: " + updatedEmail);

        System.out.print("\nEnter a character or sequence to search (e.g., cse, 2025): ");
        String sequence = scanner.nextLine();
        boolean containsSeq = trimmedEmail.contains(sequence);
        System.out.println("Contains \"" + sequence + "\": " + containsSeq);

        System.out.print("\nEnter a second email address to compare: ");
        String secondEmail = scanner.nextLine().trim();
        if (trimmedEmail.equalsIgnoreCase(secondEmail)) {
            System.out.println("Comparison Result: Both email addresses are identical (ignoring case).");
        } else {
            System.out.println("Comparison Result: The email addresses are different.");
        }

        scanner.close();
    }
}
