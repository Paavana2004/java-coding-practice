import java.util.Scanner;

public class OctalCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number :");
        String number = sc.next();
        boolean octal = true;

        for (int index = 0; index <= number.length() - 1; index++) {
            char ch = number.charAt(index);
            if ((ch < '0') || ch > '7') {
                octal = false;
                break;
            }
        }
        if (octal) {
            System.out.println("This is octal.");
        } else {
            System.out.println("This is not octal.");
        }

    }
}

