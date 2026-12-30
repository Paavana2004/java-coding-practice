
import java.util.Scanner;

public class radix3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number :");
        String number = sc.next();
        boolean isHexaDecimal = true;

        for (int index = 0; index < number.length(); index++) {
            char ch = number.charAt(index);
            if ((ch >= '0' && ch <= '9') || (ch >= 'A' && ch <= 'F') || (ch >= 'a' && ch <= 'f')) {
            } else {

                isHexaDecimal = false;
                break;
            }
        }

            if (isHexaDecimal) {
                System.out.println("HexaDecimal");
            } else {
                System.out.println("Not Hexadecimal");
            }
        }
    }
}
