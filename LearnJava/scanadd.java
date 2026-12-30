import java.util.Scanner;

public class scanadd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a, b, c;
        System.out.println("Enter the first number :");
        a = sc.nextInt();
        System.out.println("Enter the Second Number :");
        b = sc.nextInt();
        c = a + b;
        System.out.println("The addition of two number is :" + c);

    }
}
