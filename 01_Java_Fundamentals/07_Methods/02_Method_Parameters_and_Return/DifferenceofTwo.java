import java.util.Scanner;

public class DifferenceofTwo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Numbers :");
        int number1 = sc.nextInt();
        System.out.println("Number 1 :" + number1);

        int number2 = sc.nextInt();
        System.out.println("Number 2 :" + number2);

        int difference = differenceOfTwoNumbers(number1, number2);
        System.out.println("The Sum of Two Numbers is: " + difference);

        sc.close();
    }

    static int differenceOfTwoNumbers(int number1, int number2) {
        int result = 0;
        result = number1 - number2;
        return result;
    }
}
