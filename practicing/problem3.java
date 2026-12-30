import java.util.Scanner;

public class problem3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the age :");
        int age = sc.nextInt();

        System.out.println("Enter the Salary :");
        long salary = sc.nextLong();

        if (age >= 21 && salary >= 30000) {
            System.out.println("Loan Approved.");
        } else {
            System.out.println("Loan not Approved.");
        }
    }
}
