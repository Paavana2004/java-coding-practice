import java.util.Scanner;

public class prime {
    public static void main(String[] args) {

        int a[] = { 12, 11, 3, 5, 2, 8 };

        for (int x : a) {
            int count = 0;
            for (int i = 2; i <= x; i++) {
                if (x % i == 0) {
                    count++;
                }
            }
            if (count == 1) {
                System.out.println(x);
            }
        }

    }
}
