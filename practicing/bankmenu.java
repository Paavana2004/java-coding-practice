import java.util.Scanner;

public class bankmenu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("===BANKING MENU===");
        System.out.println("1. Check Balance");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Transfer");
        System.out.println("5. Exit");

        System.out.println();
        System.out.println("Enter your choice :");
        int choice = sc.nextInt();

        performOperation(choice);

    }

    static void checkBalance() {
        System.out.println("Checking Balance.");
    }

    static void deposit() {
        System.out.println("Deposit Selected.");
    }

    static void withdraw() {
        System.out.println("Withdraw selected.");
    }

    static void transfer() {
        System.out.println("Transfer Selected.");
    }

    static void performOperation(int choice) {
        switch (choice) {
            case 1:
                checkBalance();
                break;

            case 2:
                deposit();
                break;

            case 3:
                withdraw();
                break;

            case 4:
                transfer();
                break;

            default:
                System.out.println("Invalid Choice.");
                break;
        }
    }
}
