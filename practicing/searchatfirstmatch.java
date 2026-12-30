import java.util.Scanner;

public class searchatfirstmatch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of array :");
        int n = sc.nextInt();
        System.out.println();

        int array[] = new int[n];
        System.out.println("Enter the array :");

        for (int i = 0; i < array.length; i++) {
            array[i] = sc.nextInt();
        }
        System.out.println();
        System.out.println("Enter the target :");
        int target = sc.nextInt();
        System.out.println();

        for (int i = 0; i <= array.length; i++) {
            if (array[i] == target) {
                System.out.println("Found at " + "a[" + i + "]");
                break;

            }
        }
    }
}
