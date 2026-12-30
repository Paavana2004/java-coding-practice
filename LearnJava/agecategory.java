import java.util.Scanner;

public class agecategory {
    public static void main(String[] args) {
        int age;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the age :");
        age = sc.nextInt();

        if ((age >= 1) && (age <= 12)) {
            System.out.println("You are a child.");
        } else if ((age >= 13) && (age <= 19)) {
            System.out.println("You are a teenager.");
        } else if ((age >= 20) && (age <= 59)) {
            System.out.println("You are an adult.");
        } else if (age >= 60) {
            System.out.println("You are a senior.");
        } else {
            System.out.println("Invalid age.");
        }
    }
}
