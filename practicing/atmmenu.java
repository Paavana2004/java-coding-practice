import java.util.Scanner;

public class atmmenu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int choice;

        do {

            displayMenu();

            System.out.println();
            System.out.println("Enter your choice :");
            choice = sc.nextInt();

            performOperation(choice);
            System.out.println();
        } while (choice != 4);
    }

    static void displayMenu() {
        System.out.println("==Menu==");
        System.out.println("1.Balance");
        System.out.println("2.Deposit");
        System.out.println("3.Withdraw");
        System.out.println("4.Exit");
    }

    static void performOperation(int choice) {
        switch ((choice)) {
            case 1:
                System.out.println("Balance Checked.");
                break;

            case 2:
                System.out.println("Money deposited.");
                break;

            case 3:
                System.out.println("Money Withdrawn.");
                break;

            case 4:
                System.out.println("Thank You...Exiting");
                break;

            default:
                System.out.println("Invalid Choice.");
                break;
        }
    }

}
