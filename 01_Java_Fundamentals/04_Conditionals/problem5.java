import java.util.Scanner;

public class problem5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the annual income :");
        long income = sc.nextLong();

        if (income <= 300000) {
            System.out.println("5 % Tax.");
        } else if (income <= 600000) {
            System.out.println("10 % Tax.");
        } else if (income <= 1000000) {
            System.out.println("20 % Tax.");
        }
    }
}
