import java.util.Scanner;

public class scholarship {
    public static void main(String[] args) {
        int marks;
        long income;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your marks :");
        marks = sc.nextInt();

        System.out.println("Enter your income.");
        income = sc.nextLong();

        if (marks >= 85) {
            if (income <= 250000) {
                System.out.println("You are eligible for scholarship.");
            } else {
                System.out.println("You are not eligible for scholarship because your income is high.");
            }

        } else {
            System.out.println("You are not eligible for scholarship because your marks is not good enough.");
        }
    }
}
