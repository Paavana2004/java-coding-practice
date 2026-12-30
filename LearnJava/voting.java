import java.util.Scanner;

public class voting {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the age :");
        int age = sc.nextInt();

        String result = (age >= 18) ? "Yes" : "No";
        switch (result) {
            case "Yes":
                System.out.println("Eligible to vote.");
                break;

            case "No":
                System.out.println("Not Eligible to vote.");
                break;

            default:
                System.out.println("Invalid age");
                break;
        }
    }
}
