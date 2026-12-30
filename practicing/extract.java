import java.util.Scanner;

public class extract {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number :");
        int number = sc.nextInt();

        for (int index = 1; index <= number; index++) {
            int digit = number % 10;

            number = number / 10;
            System.out.println(digit);
        }
    }
}
