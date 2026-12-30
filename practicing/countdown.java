import java.util.Scanner;

public class countdown {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number : ");
        int number = sc.nextInt();
        System.out.println();

        for (int i = number; i > 0; i--) {
            System.out.print(i + "  ");
        }
    }
}
