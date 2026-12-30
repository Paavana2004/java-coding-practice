import java.util.Scanner;

public class radix1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number :");
        String number = sc.next();
        boolean decimal = true;

        for (int index = 0; index <= number.length() - 1; index++) {
            char ch = number.charAt(index);
            if (ch < '0' || ch > '9') {
                decimal = false;
                break;
            }
        }
        if (decimal) {
            System.out.println("This is decimal.");
        } else {
            System.out.println("This is not decimal.");
        }
    }
}
