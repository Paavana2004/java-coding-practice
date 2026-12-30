import java.util.Scanner;

public class decreasing {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number :");
        int num1 = sc.nextInt();

        System.out.println("The number " + num1 + " is decremented by 10 ");
        // FOR LOOP
        // for (int index = num1; index >= 10; index = index - 10) {
        // System.out.println(index);
        // }

        // WHILE LOOP
        // int index = num1;
        // hile (index >= 1) {
        // System.out.println(index);
        // index = index - 10;
        // }

        // DO WHILE LOOP
        int index = num1;
        do {
            System.out.println(index);
            index = index - 10;
        } while (index >= 1);
    }
}
