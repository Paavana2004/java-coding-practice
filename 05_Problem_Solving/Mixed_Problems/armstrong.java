import java.util.Scanner;

public class armstrong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number :");
        int number = sc.nextInt();
        int original = number;

        // count of the digits
        int count = 0;
        while (number > 0) {
            count++;
            number = number / 10;
        }
        // calculating sum of powers

        number = original;
        int sum = 0;
        while (number > 0) {
            int digit = number % 10;
            number = number / 10;

            int power = 1;
            for (int i = 1; i <= count; i++) {
                power = power * digit;
            }
            sum = sum + power;
        }
        if (sum == original) {
            System.out.println("It is an Armstrong Number.");
        } else {
            System.out.println("It is not an Armstrong number.");
        }
        System.out.println("The number of digits are :" + count);
    }
}
