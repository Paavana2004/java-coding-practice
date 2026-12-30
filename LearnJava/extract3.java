import java.util.Scanner;

public class extract3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number :");
        int digit = sc.nextInt();

        // why no for loop ? because for loop maadbeku andre string irbekithu
        // int digit = 54321;
        int count = 0;
        while (digit > 0) {
            int num = digit % 10;
            count++;
            digit = digit / 10;

            // System.out.println(digit);

        }
        System.out.println(count);

    }
}
