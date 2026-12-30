import java.util.Scanner;

public class positive {
    public static void main(String[] args) {
        int num1;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number :");
        num1 = sc.nextInt();

        if (num1 >= 0) {
            System.out.println("The number is Positive.");
        } else {
            System.out.println("The number is negative.");
        }
    }
}
