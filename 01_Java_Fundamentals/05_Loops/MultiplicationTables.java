import java.util.Scanner;

public class MultiplicationTables {
    public static void main(String[] args) {
        // Scanner sc = new Scanner(System.in);
        // System.out.println("Enter the number :");
        // int number = sc.nextInt();
        // System.out.println();
        for (int j = 1; j <= 5; j++) {
            for (int i = 1; i <= 10; i++) {
                int result = j * i;
                System.out.println(j + " * " + i + " = " + result);
            }
            System.out.println();
        }
    }
}
