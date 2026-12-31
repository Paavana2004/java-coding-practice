import java.util.Scanner;

public class days1 {
    public static void main(String[] args) {
        String days;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the day :");
        days = sc.next();

        if (days.equals("Saturday") || days.equals("Sunday")) {
            System.out.println("Its a Holiday.");
        } else {
            System.out.println("Its a working day.");
        }
    }
}
