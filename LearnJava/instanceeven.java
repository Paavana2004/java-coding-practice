import java.util.Scanner;

public class instanceeven {
    boolean isEvenOdd(int num) {
        return num % 2 == 0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number :");
        int num = sc.nextInt();

        instanceeven i = new instanceeven();
        boolean result = i.isEvenOdd(num);
        System.out.println(result);

    }
}
