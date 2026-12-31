import java.util.Scanner;

public class Logincheck {
    public static void main(String[] args) {
        String username;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Username :");
        username = sc.next();

        String password;
        System.out.println("Enter the password :");
        password = sc.next();

        if (username.equals("admin") && password.equals("1234")) {
            System.out.println("Login Successfull.");
        } else {
            System.out.println("Login Unsuccessful.");
        }
    }
}
