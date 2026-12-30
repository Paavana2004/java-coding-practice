import java.util.Scanner;

public class areaofsquare {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the side of square :");
        int side = sc.nextInt();

        int area = areaofsquare(side);
        System.out.println("The area of the square : " + area);
    }

    static int square(int side) {
        return side * side;
    }

    static int areaofsquare(int side) {
        return square(side);
    }
}
