import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter student email: ");
        String email = sc.nextLine();

        // 1. Length of email
        System.out.println("Length: " + email.length());

        // 2. Extract username
        int pos = email.indexOf("@");
        String username = email.substring(0, pos);
        System.out.println("Username: " + username);

        // 3. Extract domain
        String domain = email.substring(pos + 1);
        System.out.println("Domain: " + domain);

        if (domain.equals("bmsce.ac.in"))
            System.out.println("Valid BMSCE Email");
        else
            System.out.println("Not a BMSCE Email");

        // 4. Convert to lowercase
        email = email.toLowerCase();
        System.out.println("Lowercase: " + email);

        // 5. Check starting prefix
        System.out.print("Enter prefix: ");
        String prefix = sc.nextLine();

        if (email.startsWith(prefix))
            System.out.println("Email starts with prefix");
        else
            System.out.println("Email does not start with prefix");

        // 6. Check ending domain
        if (email.endsWith("bmsce.ac.in"))
            System.out.println("Email ends with valid domain");
        else
            System.out.println("Invalid domain ending");

        // 7. Replace domain
        String updated = email.replace("bmsce.ac.in", "cse.bmsce.ac.in");
        System.out.println("Updated Email: " + updated);

        // 8. Check character or sequence
        System.out.print("Enter sequence to search: ");
        String search = sc.nextLine();

        if (email.contains(search))
            System.out.println("Sequence found");
        else
            System.out.println("Sequence not found");

        // 9. Remove leading and trailing spaces
        System.out.println("Trimmed Email: " + email.trim());

        // 10. Compare two emails
        System.out.print("Enter another email: ");
        String email2 = sc.nextLine();

        if (email.trim().equalsIgnoreCase(email2.trim()))
            System.out.println("Both emails are identical");
        else
            System.out.println("Emails are different");

        sc.close();
    }
}