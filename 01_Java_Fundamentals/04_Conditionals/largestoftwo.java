import java.util.Scanner;

public class largestoftwo {
    public static void main(String[] args) {
        int num1, num2;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of num1 :");
        num1 = sc.nextInt();

        System.out.println("Enter the value of num2 :");
        num2 = sc.nextInt();

        if (num1 > num2) {
            System.out.println("Number1 is greater than Number2.");

        } else {
            System.out.println("Number2 is greater than Number1.");
        }
    }
}
