import java.util.Scanner;

public class evenorodd2 {

    void checkEvenOdd(int num) {
        if (num % 2 == 0) {
            System.out.println("Even");
        } else {
            System.out.println("Odd");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number : ");
        int num = sc.nextInt();

        evenorodd2 m = new evenorodd2();
        m.checkEvenOdd(num);
    }

}