import java.util.Scanner;

public class largestofarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size :");
        int n = sc.nextInt();

        int a[] = new int[n];
        System.out.print("Enter the elements :");

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        largestofarray obj = new largestofarray();
        int result = obj.findTheLargest(a);
        System.out.println("The Largest of array :" + result);
    }

    int findTheLargest(int... a) {
        int largest = a[0];
        for (int x : a) {
            if (x > largest) {
                largest = x;
            }
        }
        return largest;
    }
}
