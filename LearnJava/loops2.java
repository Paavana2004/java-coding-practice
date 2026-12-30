import java.util.Scanner;

public class loops2 {
    public static void main(String[] args) {
        int result = 0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the power :");
        int power = sc.nextInt();
        System.out.println("Enter the end: ");
        int end = sc.nextInt();
        // FOR LOOP
        // for (int start = 1; start <= end; start = start * power) {
        // result = start;
        // System.out.println("The power of " + power + " is " + result);

        // WHILE LOOP
        // int start = 1;
        // while (start <= end) {

        // if (start <= end) {

        // System.out.println(start);
        // start = start * power;
        // }

        // DO-WHILE LOOP
        int start = 1;
        do {
            System.out.println(start);
            start = start * power;
        } while (start <= end);
    }
}
