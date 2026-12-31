import java.util.Scanner;

public class cubecallsquare {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number :");
        int number = sc.nextInt();

        int result = cubeNumber(number);
        System.out.println("Cube = " + result);
    }

    static int squareNumbers(int number) {
        return number * number;
    }

    static int cubeNumber(int value) {
        return squareNumbers(value) * value;
    }
}
