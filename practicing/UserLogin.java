import java.util.Scanner;

public class UserLogin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        for (int name = 1; name <= 3; name++) {
            System.out.println("Enter the UserName :");
            String userName = sc.next();

            System.out.println("Enter the Password :");
            String password = sc.next();
            if (userName.equals("admin") && password.equals("java123")) {
                System.out.println("Success.");
                break;
            } else {
                if (name == 3)
                    System.out.println("Locked.");
            }
        }

    }

}
