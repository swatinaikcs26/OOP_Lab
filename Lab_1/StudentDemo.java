import java.util.Scanner;

class Student {
    String usn;
    String name;

    // Method to accept student details
    void acceptDetails(Scanner sc) {
        System.out.print("Enter USN: ");
        usn = sc.nextLine();
        System.out.print("Enter Name: ");
        name = sc.nextLine();
    }

    // Method to display student details
    void displayDetails() {
        System.out.printf("%-15s %-25s%n", usn, name);
    }
}

public class StudentDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of students: ");
        int n = sc.nextInt();
        sc.nextLine(); 
                Student[] students = new Student[n];


        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Student " + (i + 1) + ":");
            students[i] = new Student();
            students[i].acceptDetails(sc);
        }

        System.out.println("\n--- Student Information ---");
        System.out.printf("%-15s %-25s%n", "USN", "Name");
        System.out.println("----------------------------------------");
        for (int i = 0; i < n; i++) {
            students[i].displayDetails();
        }

        sc.close();
    }
}
