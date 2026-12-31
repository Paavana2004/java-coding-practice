import java.util.Scanner;

public class ReverseNumberInput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number :");
        int number = sc.nextInt();
        int reverse = 0;

        for (int index = 1; index <= number; index++) {
            int digit = number % 10;
            reverse = reverse * 10 + digit;
            number = number / 10;

        }
        System.out.println(reverse);
    }
}

