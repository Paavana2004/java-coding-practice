import java.util.Scanner;

public class radix2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number :");
        String number = sc.next();
        boolean isDecimal = true;

        for (int index = 1; index <= number.length(); index++) {
            char ch = number.charAt(index);
            if (ch < '0' && ch > '9') {
                isDecimal = false;
                break;
            }
            if (isDecimal) {
                System.out.println("Decimal");
            } else {
                System.out.println("Not decimal");
            }
        }
    }
}
