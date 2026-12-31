import java.util.Scanner;

public class functionday21 {
    public static void main(String[] args) {
        /*
         * Scanner sc = new Scanner(System.in);
         * System.out.println("Enter the number of Elements :");
         * int n = sc.nextInt();
         * 
         * 
         * System.out.println("Enter the elements of array :");
         * int[] numbers = new int[n];
         */
        // }

        /*
         * static int[] getEvenNumbers(int[] number) {
         * return number;
         * }
         */

        int number = 10;
        number = makeItHalf(number);
        System.out.println(number);
    }

    public static int makeItHalf(int number) {
        return number = number / 2;
        // System.out.println(number);
    }

}
