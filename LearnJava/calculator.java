
import java.util.Scanner;

public class calculator {
    public static void main(String[] args) {
        int num1, num2;
        char operator;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first number :");
        num1 = sc.nextInt();

        System.out.println("Enter the second number :");
        num2 = sc.nextInt();

        System.out.println("Enter the operator :");
        operator = sc.next().charAt(0);
        switch (operator) {
            case '+':
                System.out.println("The sum of two numbers is :" + (num1 + num2));
                break;

            case '-':
                System.out.println("The subtracted number is :" + (num1 - num2));
                break;

            case '*':
                System.out.println("the product of two numbers is :" + (num1 * num2));
                break;

            case '/':
                System.out.println("the divison of two numbers is :" + (num1 + num2));
                break;

            default:
                System.out.println("Invalid operator.");
                break;
        }

    }
}
