import java.util.Scanner;

public class largest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the numbers :");
        int number1 = sc.nextInt();
        int number2 = sc.nextInt();
        int number3 = sc.nextInt();

        int largestNumber = largest(number3, number1, number2);
        System.out.println("The largest number is : " + largestNumber);
    }

    static int max(int number1, int number2) {
        if (number1 > number2) {
            return number1;
        } else {
            return number2;
        }
    }

    static int largest(int number3, int number1, int number2) {
        if (max(number1, number2) > number3) {
            return max(number1, number2);
        } else {
            return number3;
        }
    }
}
