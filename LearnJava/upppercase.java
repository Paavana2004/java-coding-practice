import java.util.Scanner;

public class upppercase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the character :");
        char letter = sc.next().charAt(0);

        if (letter >= 'A' && letter <= 'Z') {
            System.out.println("The character is uppercase.");
        } else if ('a' >= letter && letter <= 'z') {
            System.out.println("The character is lowercase.");
        } else {
            System.out.println("Invalid character.");
        }
    }
}
