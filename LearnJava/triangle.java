import java.util.Scanner;

public class triangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        float b, h;
        float triangle;
        System.out.println("Enter the breadth of a triangle :");
        b = sc.nextFloat();
        System.out.println("Enter the height of the triangle :");
        h = sc.nextFloat();
        triangle = 0.5f * b * h;
        System.out.println("The area of the triangle is : " + triangle);
    }
}
