import java.util.Scanner;

public class conditional {
    public static void main(String[] args) {
        /* int age = 17; */

        int age;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Youe age : ");
        age = sc.nextInt();

        if (age >= 18) {
            System.out.println("The person is eligible to vote.");
        } else {
            System.out.println("The person is not eligible to vote.");
        }
    }
}
