import java.util.Scanner;

public class extract1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number :");
        int digit = sc.nextInt();

        // why no for loop ? because for loop maadbeku andre string irbekithu
        // int digit = 54321;

        while (digit > 0) {
            int num = digit % 10;
            digit = digit / 10;

            System.out.println(num);

        }

    }
}
