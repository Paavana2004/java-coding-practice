import java.util.Scanner;

public class conditional1 {
    public static void main(String[] args) {
        int age;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your age :");
        age = sc.nextInt();
        if (age >= 18) {
            System.out.println("Eligible to Vote");
        } else if (age < 18 && age > 0) {
            System.out.println("Not Eligible");
        } else {
            System.out.println("Invalid age.");
        }
    }
}
