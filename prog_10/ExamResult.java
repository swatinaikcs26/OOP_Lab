import java.util.Scanner;

enum Result {
    PASS, FAIL, ABSENT
}

class Student {
    String USN;
    String Name;
    Integer Marks;
    Result status;

    void calculateResult() {
        // Unboxing
        int m = Marks;

        if (m == -1) {
            status = Result.ABSENT;
        }
        else if (m >= 40) {
            status = Result.PASS;
        }
        else {
            status = Result.FAIL;
        }
    }

    void display() {
        System.out.println("\n--- Student Result ---");
        System.out.println("USN          : " + USN);
        System.out.println("Name         : " + Name);
        System.out.println("Marks        : " + Marks);
        System.out.println("Result Status: " + status);
    }
}

public class ExamResult {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Student s = new Student();

        System.out.print("Enter USN: ");
        s.USN = sc.nextLine();

        System.out.print("Enter Name: ");
        s.Name = sc.nextLine();

        System.out.print("Enter Marks: ");
        int marks = sc.nextInt();

        // Autoboxing
        s.Marks = marks;

        s.calculateResult();
        s.display();

        sc.close();
    }
}
