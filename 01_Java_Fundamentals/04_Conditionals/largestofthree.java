import java.util.Scanner;

public class largestofthree {
    public static void main(String[] args) {
        int num1, num2, num3;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of Number1 :");
        num1 = sc.nextInt();

        System.out.println("Enter the value of NUmber2 :");
        num2 = sc.nextInt();

        System.out.println("Enter the value of NUmber3 :");
        num3 = sc.nextInt();

        if ((num1 > num2) && (num1 > num3)) {
            System.out.println("Number1 is greater than number2 and number3.");

        } else if ((num2 > num1) && (num2 > num3)) {
            System.out.println("Number2 is greater than number1 and number3. ");
        } else {
            System.out.println("Number3 is Greater than number2 and number3.");
        }
    }
}
