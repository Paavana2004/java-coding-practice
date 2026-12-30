import java.util.Scanner;

public class reverse3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number :");
        int num = sc.nextInt();
        int reverse = 0;
        // for both positive and negative values
        while ((num > 0) || (num < 0)) {
            int digit = num % 10; // to extract
            reverse = reverse * 10 + digit;
            num = num / 10;

        }
        System.out.println(reverse);
    }
}
