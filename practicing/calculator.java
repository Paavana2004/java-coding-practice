import java.util.Scanner;

public class calculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the side :");
        int side = sc.nextInt();
        int square = area(side);
        System.out.println("The area of the square :" + square);
        System.out.println();

        System.out.print("Enter the length :");
        int length = sc.nextInt();
        System.out.print("Enter the breadth :");
        int breadth = sc.nextInt();
        int rectangle = area(length, breadth);
        System.out.println("The area of the rectangle :" + rectangle);
        System.out.println();

        System.out.print("Enter the radius of circle :");
        int radius = sc.nextInt();
        double circle = area(radius);
        System.out.println("THe area of Circle :" + circle);

    }

    static int area(int side) {
        return side * side;

    }

    static int area(int length, int breadth) {
        return length * breadth;
    }

    static double area(double radius) {
        return 3.14 * radius * radius;
    }
}
