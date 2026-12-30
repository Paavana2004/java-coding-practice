import java.util.Scanner;

public class palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number :");
        int num = sc.nextInt();
        int reverse = 0;
        int original = num;
        while (num > 0) {

            int digit = num % 10;// extract
            reverse = reverse * 10 + digit;
            num = num / 10;

        }
        System.out.println("The Number before reversing is :" + original);
        System.out.println("The number after reversing is : " + reverse);
        System.out.println();
        if (original == reverse) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not a palindrome ");
        }
    }
}
