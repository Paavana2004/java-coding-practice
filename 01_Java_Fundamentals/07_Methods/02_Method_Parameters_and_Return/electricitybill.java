import java.util.Scanner;

public class electricitybill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Number of units used :");
        int units = sc.nextInt();

        electricitybill bill = new electricitybill();
        double amount = bill.calculateBillAmount(units);
        System.out.println("The Amount to be paid is:" + amount + " Rs");
    }

    double calculateBillAmount(int units) {
        if (units <= 100) {
            return units * 2;
        }
        if (units <= 200) {
            return units * 4;
        }
        if (units <= 300) {
            return units * 6;
        } else {
            return units * 8;
        }
    }
}
