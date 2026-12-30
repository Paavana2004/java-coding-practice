import java.util.Scanner;

public class conditional2 {
    public static void main(String[] args) {
        int age;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your age :");
        age = sc.nextInt();

        System.out.println("Indian Citizenship :");
        boolean citizen = sc.nextBoolean();

        if (age >= 18) {
            if (citizen) {
                System.out.println("You have a citizenship in India.");
            } else {
                System.out.println("You dont have the citizenship in India.");
            }
            System.out.println("You are eligible to vote");
        } else {
            System.out.println("You are not eligible to vote.");
        }
    }
}
