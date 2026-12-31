
import java.util.Scanner;

public class loops {
    public static void main(String[] args) {
        // Forward loop
        /*
         * for (int index = 1; index <= 5; index++) {
         * String result = "ALGO";
         * System.out.println(result);
         * }
         */
        // Infinite for loop
        /*
         * for (int value = 1; value <= 5;) {
         * System.out.println("algo");
         * }
         */
        /*
         * for (;;) {
         * System.out.println();
         * }
         */
        // for (int index = 1; index <= 10; index = index + 2) {
        // System.out.println(index);

        // for (int index = 10; index >= 1; index--) {
        // System.out.println(index);
        // }
        // for (int index = -1; index >= -10; index--) {
        // System.out.println(index);
        // }

        // for (char c = 'A'; c <= 'Z'; c++) {
        // System.out.println(c);
        // }

        // for (double d = 1.1; d <= 2.0; d += 0.1) {
        // System.out.println(d);
        // }

        // for (int index = 1; index <= 15; index += 3) {
        // System.out.println(index);
        // }

        // for (int index = 50; index <= 1; index -= 5) {
        // System.out.println(index);
        // }

        // for (int index = 10; index >= 1; index--) {
        // System.out.println(index);
        // }

        // for (int index = 50; index >= 1; index -= 5) {
        // System.out.println(index);
        // }

        // for (char index = 'Z'; index >= 'A'; index--) {
        // System.out.println(index);
        // }

        // for (int index = 1; index <= 100; index++) {
        // System.out.println(index);
        // }

        // for (int index = 1; index <= 10; index++) {
        // System.out.println(5 * index);
        // }

        // for (int index = 1; index <= 10; index++) {
        // System.out.println(index * index);
        // }

        // for (int index = 1; index <= 10; index++) {
        // System.out.println(index * index * index);
        // }
        int sum = 0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number: ");
        int n = sc.nextInt();

        System.out.println();
        for (int index = 1; index <= n; index++) {
            sum = sum + index;
            System.out.println(sum);
        }
    }
}
