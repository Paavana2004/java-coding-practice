import java.util.Scanner;

public class problem2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the marks :");
        int marks = sc.nextInt();

        if (marks > 35 && marks <= 100) {
            System.out.println("Pass");
        } else {
            System.out.println("Fail");
        }
    }
}
