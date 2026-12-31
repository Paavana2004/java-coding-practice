import java.util.Scanner;

public class SimpleInterest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the amount :");
        int amount = sc.nextInt();

        System.out.println("Enter the rate os Interest");
        int intrest = sc.nextInt();

        System.out.println("Enter the time period :");
        int time = sc.nextInt();

        int result = getInterestamount(amount, time, intrest);
        System.out.println(result);
    }

    static int getInterestamount(int amount, int time, int intrest) {
        int simpleInterest = (amount * intrest * time) / 100;
        return simpleInterest;
    }
}
