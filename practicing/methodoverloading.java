
import java.util.*;

public class methodoverloading {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the numbers : ");
        int number1 = sc.nextInt();
        int number2 = sc.nextInt();
        int number3 = sc.nextInt();
        double number4 = sc.nextDouble();
        double number5 = sc.nextDouble();

        methodoverloading method = new methodoverloading();
        int result1 = method.add(number1, number2);
        int result2 = method.add(number1, number2, number3);
        double result3 = method.add(number3, number4);
        System.out.println(result1);
        System.out.println(result2);
        System.out.println(result3);

        sc.close();
    }

    int add(int number1, int number2) {
        return number1 + number2;
    }

    int add(int number1, int number2, int number3) {
        return number1 + number2 + number3;
    }

    double add(double number4, double number5) {
        return number4 + number5;
    }
}
