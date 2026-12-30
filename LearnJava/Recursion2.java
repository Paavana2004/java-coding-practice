import java.util.Scanner;

public class Recursion2 {
    public static void main(String[] args) {
        // fun1(5);
        // fun2(5);
        int result = sum(3);
        System.out.println(result);
    }

    static void fun1(int n) {
        if (n < 1) {
            return;
        }
        System.out.println(n);
        fun1(n - 1);
    }

    static void fun2(int n) {
        int count = 0;
        if (n < 0) {
            return;
        }
        fun2(n);
        count++;
        System.out.println(count);
    }

    static int sum(int n) {
        int value = 0;
        if (n > 0) {
            value = n + sum(n - 1);

        }
        return value;
    }
}
