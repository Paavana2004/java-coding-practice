import java.util.Scanner;

public class sumofarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of Array :");
        int n = sc.nextInt();

        int a[] = new int[n];
        System.out.print("Enter the elements of an array :");

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        sumofarray obj = new sumofarray();
        int result = obj.sumOfArray(a);
        System.out.println("The Sum of Array :" + result);
    }

    int sumOfArray(int a[]) {
        int sum = 0;
        for (int x : a) {
            sum += x; // sum = sum+x
        }
        return sum;
    }
}
