import java.util.Scanner;

public class tables {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number :");
        int num1 = sc.nextInt();
        int result = 0;
        System.out.println("The multiple of " + num1 + " is ");

        // FOR LOOP
        // for (int index = 1; index <= 10; index++) {
        // result = num1 * index;
        // System.out.println(num1 + " * " + index + " = " + result);
        // }

        // WHILE LOOP
        // int index = 1;
        // while (index <= 10) {
        // result = num1 * index;
        // System.out.println(num1 + " * " + index + " = " + result);

        // index++;
        // }

        // do while
        int index = 1;
        do {
            result = num1 * index;
            System.out.println(num1 + " * " + index + " = " + result);
            index++;
        } while (index <= 10);
    }
}
