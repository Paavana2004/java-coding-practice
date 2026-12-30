import java.util.Scanner;

public class avgcallssum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number1 :");
        int number1 = sc.nextInt();

        System.out.println("Enter number2 :");
        int number2 = sc.nextInt();

        System.out.println("Enter number3 :");
        int number3 = sc.nextInt();

        int averageofThree = average(number1, number2, number3);
        System.out.println("The average of three is :" + averageofThree);
    }

    static int sum(int number1, int number2, int number3) {
        return number1 + number2 + number3;

    }

    static int average(int value1, int value2, int value3) {
        return sum(value1, value2, value3) / 3;
    }
}
