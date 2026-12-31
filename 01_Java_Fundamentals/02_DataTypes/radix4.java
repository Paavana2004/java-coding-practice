import java.util.Scanner;

public class radix4 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number:");
        String number = sc.next();

        boolean isBinary = true;

        for (int index = 0; index < number.length(); index++) {

            char ch = number.charAt(index);

            if (ch == '0' || ch == '1') {

            } else {
                isBinary = false;
                break;
            }
        }

        if (isBinary) {
            System.out.println("Binary");
        } else {
            System.out.println("Not Binary");
        }
    }
}