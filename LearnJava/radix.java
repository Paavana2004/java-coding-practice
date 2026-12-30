import java.util.Scanner;

public class radix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number :");
        String number1 = sc.next();

        boolean octal = true;
        for (int index = 0; index <= number1.length(); index++) {
            char ch = number1.charAt(index);
            if (ch < '8' && ch > '0') {
                System.out.println("octal ");
            } else {
                System.out.println(octal = false);
            }

        }
    }
}