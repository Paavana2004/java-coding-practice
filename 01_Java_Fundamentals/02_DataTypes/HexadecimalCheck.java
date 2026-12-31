import java.util.Scanner;

public class HexadecimalCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number :");
        String number = sc.next();
        boolean Hexadecimal = true;

        for (int index = 0; index <= number.length() - 1; index++) {
            char ch = number.charAt(index);
            if ((ch < '0' || ch > '9') && (ch < 'A' || ch > 'F')) {
                Hexadecimal = false;
                break;
            }
        }
        if (Hexadecimal) {
            System.out.println("This is Hexadecimal.");
        } else {
            System.out.println("This is not Hexadecimal.");
        }
    }
}

