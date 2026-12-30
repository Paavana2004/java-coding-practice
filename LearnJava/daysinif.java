import java.util.Scanner;

public class daysinif {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the day number :");
        int days = sc.nextInt();

        if (days == 1) {
            System.out.println("Monday");
        } else if (days == 2) {
            System.out.println("Tueday");
        } else if (days == 3) {
            System.out.println("wednesday");
        } else if (days == 4) {
            System.out.println("Thursday");
        } else if (days == 5) {
            System.out.println("Friday");
        } else if (days == 6) {
            System.out.println("Saturday");
        } else if (days == 7) {
            System.out.println("Sunday");
        } else {
            System.out.println("Invalid day.");
        }
    }
}
