import java.util.Scanner;

public class tens {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int start;
        System.out.println("Enter the start :");
        start = sc.nextInt();

        System.out.println("Enter the end :");
        int end = sc.nextInt();
        for (int index = start; index <= end; index = index * 10) {
            System.out.println("The given number is multiplied by 10 :" + index);
        }
    }
}
