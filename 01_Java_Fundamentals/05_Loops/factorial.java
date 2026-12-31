import java.util.Scanner;

public class factorial {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number:");
        int number = sc.nextInt();

        int factorial = 1;

        for (int index = 1; index <= number; index++) {

            factorial = factorial * index;
        }

        System.out.println("Factorial = " + factorial);
    }
}