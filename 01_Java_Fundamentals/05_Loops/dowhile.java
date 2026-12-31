import java.util.Scanner;

public class dowhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number;
        do {
            System.out.println("===Menu===");
            System.out.println("1.Add");
            System.out.println("2.Subtract");
            System.out.println("3.Multiplication");
            System.out.println("4.Exit");

            System.out.println("Enter your choice :");
            number = sc.nextInt();

        } while (number != 4);
    }
}
