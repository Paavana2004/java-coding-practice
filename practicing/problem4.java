import java.util.Scanner;

public class problem4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Username : ");
        String username = sc.next();

        System.out.println("Enter Password : ");
        String password = sc.next();

        String name = "admin";
        String lock = "java123";
        if (username.equals(name) && password.equals(lock)) {
            System.out.println("Login Successfull.");
        } else {
            System.out.println("Login Unsuccessfull.");
        }

    }
}
