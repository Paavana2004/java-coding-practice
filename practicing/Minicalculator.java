import java.util.Scanner;

public class Minicalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number1 :");
        int number1 = sc.nextInt();
        System.out.println("Enter number2 :");
        int number2 = sc.nextInt();

        System.out.println("Enter the operator :");
        char choice = sc.next().charAt(0);
        switch (choice) {
            case '+':
                int result1 = additionOfTwo(number1, number2);
                System.out.println(result1);
                break;

            case '-':
                int result2 = subtractionOfTwo(number1, number2);
                System.out.println(result2);
                break;

            case '*':
                int result3 = multiplicationOfTwo(number1, number2);
                System.out.println(result3);
                break;

            case '/':
                int result4 = divisionOfTwo(number1, number2);
                System.out.println(result4);
                break;

            default:
                System.out.println("Invalid Operator.");
        }
    }

    static int additionOfTwo(int number1, int number2) {
        return number1 + number2;
    }

    static int subtractionOfTwo(int number1, int number2) {
        return number1 - number2;
    }

    static int multiplicationOfTwo(int number1, int number2) {
        return number1 * number2;
    }

    static int divisionOfTwo(int number1, int number2) {
        return number1 / number2;
    }
}
